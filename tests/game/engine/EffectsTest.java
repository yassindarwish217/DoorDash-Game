package game.engine;

import game.engine.cards.*;
import game.engine.dataloader.DataLoader;
import game.engine.monsters.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static game.engine.Game.Action.POWER;
import static game.engine.GameEvent.Kind.*;
import static game.engine.RegressionTest.with;
import static game.engine.Role.*;
import static org.junit.jupiter.api.Assertions.*;

class EffectsTest {
    private final List<GameEvent> events = new ArrayList<>();
    private final Energy energy = new Energy(events, Rules.ORIGINAL);

    private Effects effects(Game game) {
        return new Effects(game.getRules(), game.getBoard(), game.getPlayer(), game.getOpponent(), events);
    }

    @Test void exactPaymentsAreNotShieldedAndFailedPurchasesAreAtomic() throws Exception {
        Game g = with(Dynamo.class);
        Player p = g.getPlayer();
        p.shielded = true;
        p.setEnergy(499);
        assertFalse(g.submit(g.command(POWER)).accepted());
        assertFalse(g.getOpponent().isFrozen());
        assertEquals(499, p.getEnergy());
        assertFalse(g.isPowerUsed());
        p.setEnergy(500);
        var result = g.submit(g.command(POWER));
        assertEquals(List.of(PAYMENT, GameEvent.Kind.POWER, FREEZE), result.events().stream().map(GameEvent::kind).toList());
        assertEquals(0, p.getEnergy());
        assertTrue(p.isShielded());
        assertTrue(g.getOpponent().isFrozen());
        g.playTurn();
        var skip = g.playTurn();
        assertEquals(SKIP, skip.events().get(0).kind());
        assertEquals(0, g.getLastDiceRoll());
        assertSame(p, g.getCurrent());
    }

    @Test void onlyGainsHaveBonusesAndBalancesCannotOverflow() throws Exception {
        for (var type : List.of(Dasher.class, Dynamo.class, MultiTasker.class, Schemer.class)) {
            Player p = with(type).getPlayer();
            p.setEnergy(100);
            energy.lose(p, 1000, "test");
            assertEquals(0, p.getEnergy());
            energy.reward(p, 50, "test");
            assertEquals(type == Dynamo.class ? 100 : type == MultiTasker.class ? 250 :
                    type == Schemer.class ? 60 : 50, p.getEnergy());
            energy.lose(p, 10, "test");
            assertEquals(p.getMonster().reward(50, Rules.ORIGINAL) - 10, p.getEnergy());
            energy.reward(p, Integer.MAX_VALUE, "test");
            assertEquals(Integer.MAX_VALUE, p.getEnergy());
            assertThrows(IllegalArgumentException.class, () -> p.setEnergy(-1));
        }
    }

    @Test void schemerPaysBeforeStealingAndShieldsPreventBothSidesOfTheft() throws Exception {
        Game g = with(Schemer.class);
        Player actor = g.getPlayer();
        actor.setEnergy(500);
        g.getOpponent().shielded = true;
        List<Player> stations = g.getBoard().getStationedMonsters();
        stations.get(0).setEnergy(3);
        var result = g.submit(g.command(POWER));
        assertEquals(PAYMENT, result.events().get(0).kind());
        assertEquals(53, actor.getEnergy());
        assertFalse(g.getOpponent().isShielded());
        assertEquals(0, stations.get(0).getEnergy());
        actor.setEnergy(Integer.MAX_VALUE - 1);
        g.getOpponent().setEnergy(5);
        energy.transfer(g.getOpponent(), actor, 10);
        assertEquals(4, g.getOpponent().getEnergy());
        assertEquals(Integer.MAX_VALUE, actor.getEnergy());
    }

    @Test void speedChangesExpireAfterSuccessfulMoves() throws Exception {
        for (var type : List.of(Dasher.class, MultiTasker.class)) {
            Game game = with(type);
            Player p = game.getPlayer();
            p.setEnergy(500);
            game.submit(game.command(POWER));
            int duration = type == Dasher.class ? 3 : 2;
            for (int left = duration; left > 0; left--) {
                p.setPosition(10);
                assertEquals(left, p.getSpeedTurns());
                effects(game).roll(1);
                assertEquals(type == Dasher.class ? 13 : 11, p.getPosition());
            }
            assertEquals(0, p.getSpeedTurns());
            assertEquals(type == Dasher.class ? 6 : 1, p.getMonster().distance(3, false, Rules.ORIGINAL));
        }
    }

    @Test void drawPileMatchesCsvWeightsAndReshuffles() throws Exception {
        Game game = with(Dynamo.class);
        Board board = game.getBoard();
        Map<String, Integer> weights = new HashMap<>();
        for (Card c : DataLoader.readCards()) weights.put(c.getName(), c.getRarity());
        List<String> first = deck(board), second = deck(board);
        assertNotEquals(first, second);
        for (var pile : List.of(first, second))
            weights.forEach((name, count) -> assertEquals(count.intValue(), Collections.frequency(pile, name)));
        assertEquals(0, board.cardsRemaining());
        Effects effects = effects(game);
        effects.roll(4);
        assertNotNull(effects.drawn());
        assertEquals(23, board.cardsRemaining());
        assertTrue(events.stream().anyMatch(e -> e.kind() == RESHUFFLE));
    }

    private List<String> deck(Board board) {
        var names = new ArrayList<String>();
        for (int i = 0; i < 24; i++) names.add(board.drawCard().getName());
        return names;
    }

    @Test void confusionRefreshesThenExpiresEvenOnSkip() throws Exception {
        Game g = with(Dynamo.class);
        Effects e = effects(g);
        new ConfusionCard("C", "", 1, 3).performAction(e);
        e.finishTurn();
        assertEquals(3, g.getCurrent().getConfusionTurns());
        new ConfusionCard("C", "", 1, 2).performAction(e);
        assertEquals(LAUGHER, g.getPlayer().getRole());
        assertEquals(SCARER, g.getOpponent().getRole());
        g.getPlayer().setFrozen(true);
        g.playTurn();
        assertEquals(1, g.getCurrent().getConfusionTurns());
        g.getOpponent().setFrozen(true);
        g.playTurn();
        assertEquals(SCARER, g.getPlayer().getRole());
        assertEquals(LAUGHER, g.getOpponent().getRole());
        assertFalse(g.getCurrent().isConfused());
    }

    @Test void swapIfBehindAndBothResetsOnlyRelocate() throws Exception {
        Game g = with(Dynamo.class);
        Player a = g.getPlayer(), b = g.getOpponent();
        a.setPosition(4);
        b.setPosition(12);
        SwapperCard swap = new SwapperCard("Swap", "", 1);
        swap.performAction(effects(g));
        swap.performAction(effects(g));
        assertEquals(12, a.getPosition());
        assertEquals(4, b.getPosition());
        assertEquals(24, g.getBoard().cardsRemaining());
        new StartOverCard("Lucky", "", 1, true).performAction(effects(g));
        assertEquals(0, b.getPosition());
        assertEquals(12, a.getPosition());
        new StartOverCard("Unlucky", "", 1, false).performAction(effects(g));
        assertEquals(List.of(a, b), g.getBoard().occupants(0));
        assertTrue(g.getBoard().occupants(4).isEmpty());
    }

    @Test void shieldTransfersAndBlocksExactlyOneLoss() throws Exception {
        Game g = with(Dynamo.class);
        Player a = g.getPlayer(), b = g.getOpponent();
        b.shielded = true;
        new ShieldCard("Shield", "", 1).performAction(effects(g));
        assertFalse(b.isShielded());
        assertTrue(a.isShielded());
        assertFalse(energy.lose(a, 100, "sock"));
        assertTrue(energy.lose(a, 100, "sock"));
        assertEquals(200, a.getEnergy());
    }
}
