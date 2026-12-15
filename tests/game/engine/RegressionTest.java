package game.engine;

import game.engine.cards.EnergyStealCard;
import game.engine.monsters.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static game.engine.Game.Action.*;
import static game.engine.Game.Rejection.*;
import static game.engine.Role.*;
import static org.junit.jupiter.api.Assertions.*;

class RegressionTest {
    static Game with(Class<? extends Monster> type) throws Exception {
        for (int seed = 0; seed < 100; seed++) {
            Game game = new Game(type == Dasher.class ? LAUGHER : SCARER, seed, Rules.ORIGINAL);
            if (type.isInstance(game.getPlayer().getMonster())) return game;
        }
        throw new AssertionError("Missing class " + type);
    }

    @Test void occupiedDoorHasNoSideEffects() throws Exception {
        Game game = with(Dynamo.class);
        Player mover = game.getPlayer(), other = game.getOpponent();
        mover.setEnergy(100);
        other.setPosition(1);
        Board board = game.getBoard();
        var events = new ArrayList<GameEvent>();
        new Effects(game.getRules(), board, mover, other, events).roll(1);
        assertEquals(GameEvent.Kind.BLOCKED, events.get(1).kind());
        assertEquals(100, mover.getEnergy());
        assertFalse(board.isActivated(1));
        assertEquals(0, mover.getPosition());
        assertEquals(other, board.occupants(1).get(0));
    }

    @Test void exactDynamoPayment() throws Exception { payment(Dynamo.class); }
    @Test void exactMultiTaskerPayment() throws Exception { payment(MultiTasker.class); }

    private void payment(Class<? extends Monster> type) throws Exception {
        Game game = with(type);
        Player actor = game.getPlayer();
        actor.setEnergy(2000);
        assertTrue(game.submit(game.command(POWER)).accepted());
        assertEquals(1500, actor.getEnergy());
    }

    @Test void theftConservesEnergy() {
        Player a = new Player(new Dynamo("A", "", SCARER, 100), Rules.ORIGINAL);
        Player b = new Player(new MultiTasker("B", "", LAUGHER, 100), Rules.ORIGINAL);
        new EnergyStealCard("Test", "", 1, 50).performAction(new Effects(Rules.ORIGINAL, null, a, b, new ArrayList<>()));
        assertEquals(150, a.getEnergy());
        assertEquals(50, b.getEnergy());
    }

    @Test void otherGameCannotReplaceDeck() throws Exception {
        Game first = new Game(SCARER);
        first.getBoard().drawCard();
        new Game(LAUGHER);
        assertEquals(23, first.getBoard().cardsRemaining());
    }

    @Test void powerOnlyOnce() throws Exception {
        Game game = with(Dasher.class);
        game.getPlayer().setEnergy(2000);
        assertTrue(game.submit(game.command(POWER)).accepted());
        assertEquals(ALREADY_USED, game.submit(game.command(POWER)).rejection());
        assertEquals(1500, game.getPlayer().getEnergy());
    }

    @Test void frozenCannotBuy() throws Exception {
        Game game = new Game(SCARER);
        game.getPlayer().setEnergy(2000);
        game.getPlayer().setFrozen(true);
        assertEquals(FROZEN, game.submit(game.command(POWER)).rejection());
    }

    @Test void noActionsAfterWin() throws Exception {
        Game game = new Game(SCARER);
        game.getPlayer().setEnergy(2000);
        game.getPlayer().setPosition(99);
        assertNotNull(game.getWinner());
        assertEquals(GAME_OVER, game.playTurn().rejection());
        assertEquals(GAME_OVER, game.submit(game.command(POWER)).rejection());
    }
}
