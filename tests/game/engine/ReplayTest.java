package game.engine;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.*;

import static game.engine.Constants.*;
import static game.engine.Game.Action.*;
import static game.engine.Game.Rejection.*;
import static game.engine.GameEvent.Kind.WIN;
import static org.junit.jupiter.api.Assertions.*;

class ReplayTest {
    private static Game game(int seed) throws Exception {
        return new Game(Role.values()[seed % 2], seed, Rules.ORIGINAL);
    }

    private static List<Object> state(Game game) {
        Board board = game.getBoard();
        List<Object> state = new ArrayList<>(List.of(game.getTurnNumber(), game.getLastDiceRoll(),
                game.isPowerUsed(), game.getCurrent().getName(), board.cardsRemaining(), game.getSeed()));
        List<Player> roster = new ArrayList<>(board.getStationedMonsters());
        roster.add(game.getPlayer());
        roster.add(game.getOpponent());
        for (Player p : roster) {
            state.add(List.of(p.getName(), p.getEnergy(), p.getPosition(), p.getRole(), p.isFrozen(),
                    p.isShielded(), p.getSpeedTurns(), p.getConfusionTurns()));
        }
        for (int i = 0; i < BOARD_SIZE; i++) if (board.isActivated(i)) state.add(i);
        return state;
    }

    private static void reject(Game game, Game.Command command, Game.Rejection expected) {
        var before = state(game);
        var result = game.submit(command);
        assertEquals(expected, result.rejection());
        assertTrue(result.events().isEmpty());
        assertNull(result.drawn());
        assertEquals(before, state(game));
    }

    @Test void illegalCommandsDoNotSpendStateOrRandomness() throws Exception {
        Game a = game(5), b = game(5);
        reject(a, new Game.Command(a.getOpponent(), 1, ROLL), WRONG_ACTOR);
        reject(a, b.command(ROLL), WRONG_ACTOR);
        reject(a, a.command(POWER), INSUFFICIENT_ENERGY);
        var original = a.command(ROLL);
        assertEquals(a.submit(original).events(), b.playTurn().events());
        reject(a, original, STALE_TURN);
        reject(a, new Game.Command(a.getPlayer(), 1, POWER), STALE_TURN);
        assertEquals(a.playTurn().events(), b.playTurn().events());
        reject(a, original, STALE_TURN);
        assertEquals(a.playTurn().events(), b.playTurn().events());
        assertEquals(state(a), state(b));
    }

    @Test void midTurnCheckpointHasNoMutableAliases() throws Exception {
        Game game = RegressionTest.with(game.engine.monsters.Dynamo.class);
        game.getPlayer().setEnergy(2000);
        game.getPlayer().shielded = true;
        game.getPlayer().confusionTurns = 2;
        game.getOpponent().confusionTurns = 2;
        game.getBoard().activate(7);
        game.getBoard().getStationedMonsters().get(0).setEnergy(1234);
        game.getBoard().drawCard();
        game.submit(game.command(POWER));
        var expected = state(game);
        var saved = game.snapshot();
        Game copy = saved.restore();
        assertEquals(expected, state(copy));
        assertNotSame(game.getBoard(), copy.getBoard());
        assertNotSame(game.getPlayer(), copy.getPlayer());
        assertNotSame(game.getBoard().getStationedMonsters().get(0), copy.getBoard().getStationedMonsters().get(0));
        reject(copy, copy.command(POWER), ALREADY_USED);
        for (int i = 0; i < 60; i++)
            assertEquals(game.getBoard().drawCard().getName(), copy.getBoard().drawCard().getName());
        copy.getBoard().activate(9);
        assertFalse(game.getBoard().isActivated(9));
        assertEquals(game.playTurn().events(), copy.playTurn().events());
        assertEquals(game.playTurn().events(), copy.playTurn().events());
        assertEquals(expected, state(saved.restore()));
        Game fresh = new Game(game.getPlayer().getOriginalRole(), game.getSeed(), game.getRules());
        assertFalse(fresh.getBoard().isActivated(7));
        assertEquals(24, fresh.getBoard().cardsRemaining());
        assertFalse(fresh.isPowerUsed());
        assertEquals(2, fresh.getBoard().occupants(0).size());
    }

    @ParameterizedTest
    @CsvSource({"5,Dynamo", "17,Schemer", "33,Schemer", "26,MultiTasker", "203,Dasher", "28,MultiTasker"})
    void completeMatchesReplayExactly(int seed, String winner) throws Exception {
        // These winner fixtures predate the expanded teams. Restore their class distribution
        // explicitly so the same six seeds still exercise the original long matches.
        Content data = Content.load();
        var legacyRoster = data.roster().stream().map(monster -> switch (monster.type()) {
            case DASHER -> monster.withRole(Role.LAUGHER);
            case SCHEMER -> monster.withRole(Role.SCARER);
            default -> monster;
        }).toList();
        Content legacy = new Content(data.cells(), data.cards(), legacyRoster);
        Game.Setup setup = new Game.Setup(Role.values()[seed % 2], seed, Rules.ORIGINAL);
        Game original = new Game(legacy, setup), repeated = new Game(legacy, setup);
        Game restored = null;
        List<GameEvent> trace = new ArrayList<>();
        while (original.getWinner() == null && original.getTurnNumber() <= 500) {
            if (restored == null && original.getTurnNumber() == 20) restored = original.snapshot().restore();
            var result = act(original);
            trace.addAll(result.events());
            assertEquals(result.events(), act(repeated).events());
            assertEquals(state(original), state(repeated));
            if (restored != null) {
                assertEquals(result.events(), act(restored).events());
                assertEquals(state(original), state(restored));
            }
        }
        assertNotNull(restored);
        assertNotNull(original.getWinner());
        assertEquals(winner, original.getWinner().getMonster().getClass().getSimpleName());
        assertTrue(original.getWinner().hasWon());
        assertEquals(WIN, trace.get(trace.size() - 1).kind());
        assertEquals(1, trace.stream().filter(e -> e.kind() == WIN).count());
        reject(original, original.command(ROLL), GAME_OVER);
        reject(original, original.command(POWER), GAME_OVER);
        System.out.printf("seed=%d turns=%d winner=%s events=%d repeated+restored=equal%n",
                seed, original.getTurnNumber(), winner, trace.size());
    }

    private Game.Result act(Game game) {
        Game.Action choice = ComputerPolicy.choose(game);
        Game.Result result = game.submit(game.command(choice));
        assertTrue(result.accepted());
        return result;
    }

    @Test void interleavingDifferentGamesCannotChangeFutureDrawsOrRolls() throws Exception {
        Game reference = game(1), first = game(1), second = game(3);
        List<GameEvent> expected = new ArrayList<>();
        for (int i = 0; i < 100; i++) expected.addAll(act(reference).events());
        List<GameEvent> observed = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            if (second.getWinner() != null) second = game(3);
            act(second);
            second.getBoard().drawCard();
            observed.addAll(act(first).events());
        }
        assertEquals(expected, observed);
        assertEquals(state(reference), state(first));
        assertThrows(UnsupportedOperationException.class, () -> first.getBoard().getStationedMonsters().clear());
    }

    @Test void computerUsesOriginalThresholdAndRespectsFreezeAndTerminalState() throws Exception {
        Game g = game(1);
        g.getCurrent().setEnergy(1499);
        assertEquals(ROLL, ComputerPolicy.choose(g));
        g.getCurrent().setEnergy(1500);
        assertEquals(POWER, ComputerPolicy.choose(g));
        g.getCurrent().setFrozen(true);
        assertEquals(ROLL, ComputerPolicy.choose(g));
        g.getCurrent().setFrozen(false);
        act(g);
        assertEquals(ROLL, ComputerPolicy.choose(g));
        g.getCurrent().setPosition(WINNING_POSITION);
        assertThrows(IllegalStateException.class, () -> ComputerPolicy.choose(g));
    }

    @Test void randomizedLegalPlayMaintainsInvariants() throws Exception {
        Random choices = new Random(1842);
        int checked = 0;
        for (int seed = 0; seed < 64; seed++) {
            Game game = game(seed);
            for (int turn = 1; turn <= 500 && game.getWinner() == null; turn++) {
                assertEquals(turn, game.getTurnNumber());
                var actor = game.getCurrent();
                if (game.can(POWER) && choices.nextBoolean()) {
                    assertTrue(game.submit(game.command(POWER)).accepted());
                    assertSame(actor, game.getCurrent());
                    assertFalse(game.can(POWER));
                    if (game.getWinner() != null) break;
                }
                boolean frozen = actor.isFrozen();
                var result = game.playTurn();
                assertTrue(result.accepted());
                assertEquals(frozen, game.getLastDiceRoll() == 0);
                if (game.getWinner() == null) assertNotSame(actor, game.getCurrent());
                Board board = game.getBoard();
                assertTrue(board.cardsRemaining() >= 0 && board.cardsRemaining() <= 24);
                assertEquals(game.getPlayer().getConfusionTurns(), game.getOpponent().getConfusionTurns());
                assertNotEquals(game.getPlayer().getRole(), game.getOpponent().getRole());
                for (Player p : List.of(game.getPlayer(), game.getOpponent())) {
                    assertTrue(p.getPosition() >= 0 && p.getPosition() < BOARD_SIZE);
                    assertTrue(p.getEnergy() >= 0 && p.getSpeedTurns() >= 0 && p.getConfusionTurns() >= 0);
                    assertTrue(board.occupants(p.getPosition()).contains(p));
                    if (p.getPosition() != 0) assertEquals(1, board.occupants(p.getPosition()).size());
                }
                for (Player p : board.getStationedMonsters()) assertTrue(p.getEnergy() >= 0);
                checked++;
            }
        }
        System.out.println("Checked individual turns=" + checked + " seeds=0..63 actionSeed=1842");
        assertTrue(checked > 0);
    }
}
