package game.engine;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class GameTest {
    @ParameterizedTest
    @EnumSource(Role.class)
    void startsWithOpposingRolesAndNoWinner(Role role) throws Exception {
        Game game = new Game(role);

        assertEquals(role, game.getPlayer().getRole());
        assertNotEquals(role, game.getOpponent().getRole());
        assertSame(game.getPlayer(), game.getCurrent());
        assertNull(game.getWinner());
    }

    @ParameterizedTest
    @EnumSource(Role.class)
    void frozenPlayerThawsAndPassesTheTurnWithoutMoving(Role role) throws Exception {
        Game game = new Game(role);
        int startingPosition = game.getPlayer().getPosition();
        game.getPlayer().setFrozen(true);

        game.playTurn();

        assertSame(game.getOpponent(), game.getCurrent());
        assertEquals(startingPosition, game.getPlayer().getPosition());
        assertFalse(game.getPlayer().isFrozen());
    }
}
