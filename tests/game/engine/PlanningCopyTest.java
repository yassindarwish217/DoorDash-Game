package game.engine;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Goal 04: computer planning copies keep what players see and replace what they cannot. */
class PlanningCopyTest {
    private static Game midGame(long seed, int turns) throws Exception {
        Game game = new Game(Content.load(), new Game.Setup(Role.SCARER, seed, Rules.CLASSIC));
        while (game.getTurnNumber() <= turns && game.getWinner() == null)
            game.submit(game.command(game.getChoice() != null ? Game.Action.MOVE : Game.Action.ROLL));
        return game;
    }

    private static List<String> visible(Game g) {
        List<String> state = new ArrayList<>();
        for (Player p : List.of(g.getPlayer(), g.getOpponent()))
            state.add(p.getName() + p.getPosition() + "/" + p.getEnergy() + p.isFrozen() + p.isShielded()
                    + p.getConfusionTurns() + p.getSpeedTurns());
        for (Player s : g.getBoard().getStationedMonsters()) state.add(s.getName() + s.getEnergy());
        for (int i = 0; i < Constants.BOARD_SIZE; i++) if (g.getBoard().isActivated(i)) state.add("door" + i);
        state.add("turn" + g.getTurnNumber() + g.getCurrent().getName() + g.isPowerUsed() + g.getLastDiceRoll()
                + g.getChoice() + g.getBoard().cardsRemaining());
        return state;
    }

    /** Events of a fixed command sequence: they expose the dice and the cards drawn. */
    private static List<GameEvent> future(Game g, int steps) {
        List<GameEvent> events = new ArrayList<>();
        for (int i = 0; i < steps && g.getWinner() == null; i++)
            events.addAll(g.submit(g.command(g.getChoice() != null ? Game.Action.BRAKE : Game.Action.ROLL)).events());
        return events;
    }

    @Test void copyKeepsEveryVisibleFact() throws Exception {
        for (long seed = 1; seed <= 20; seed++) {
            Game game = midGame(seed, 25);
            assertEquals(visible(game), visible(game.planningCopy(seed * 31)));
        }
    }

    @Test void copyReplacesDiceDeckOrderAndSeed() throws Exception {
        Game game = midGame(3, 20);
        Game real = game.snapshot().restore();
        Game copy = game.planningCopy(77);
        assertEquals(77, copy.getSeed());
        assertNotEquals(future(real, 60), future(copy, 60));
        // The same planning seed reproduces the same imagined future.
        assertEquals(future(game.planningCopy(77), 60), future(game.planningCopy(77), 60));
    }

    @Test void hiddenStateOfTheSourceCannotReachTheCopy() throws Exception {
        // Two games with the same visible state but different dice and deck order: give one the other's
        // visible state by copying it with a planning seed, then compare their planning copies.
        for (long seed = 1; seed <= 15; seed++) {
            Game game = midGame(seed, 30);
            Game sameViewOtherHidden = game.planningCopy(seed ^ 0x5bd1e995L);
            assertEquals(visible(game), visible(sameViewOtherHidden));
            assertEquals(future(game.planningCopy(9), 80), future(sameViewOtherHidden.planningCopy(9), 80));
        }
    }

    @Test void planningNeverChangesTheLiveGame() throws Exception {
        Game game = midGame(11, 18);
        Game reference = game.snapshot().restore();
        Game copy = game.planningCopy(5);
        future(copy, 100);
        assertEquals(visible(reference), visible(game));
        assertEquals(future(reference, 40), future(game, 40));
    }

    @Test void copyMidChoiceKeepsTheChoice() throws Exception {
        for (long seed = 1; seed < 200; seed++) {
            Game game = midGame(seed, 10);
            if (game.getWinner() != null) continue;
            game.submit(game.command(Game.Action.ROLL));
            if (game.getChoice() == null) continue;
            Game copy = game.planningCopy(1);
            assertEquals(game.getChoice(), copy.getChoice());
            assertTrue(copy.can(Game.Action.BRAKE));
            assertFalse(copy.can(Game.Action.ROLL));
            return;
        }
        fail("No choice found");
    }
}
