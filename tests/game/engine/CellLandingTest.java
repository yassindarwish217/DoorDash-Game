package game.engine;

import game.engine.cells.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import static game.engine.GameEvent.Kind.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Goal 10: one case per board cell. Each case steps a racer onto the cell from the one before it and
 * checks the path geometry and the exact effect that tile resolves under the Classic rules.
 */
class CellLandingTest {
    static IntStream cells() { return IntStream.range(0, Constants.BOARD_SIZE); }

    @ParameterizedTest(name = "cell {0}")
    @MethodSource("cells")
    void eachCellIsOnThePathAndResolvesItsOwnEffect(int index) throws Exception {
        var point = Board.coordinate(index);
        assertEquals(index, Board.index(point.row(), point.column()));
        if (index > 0) {
            var previous = Board.coordinate(index - 1);
            assertEquals(1, Math.abs(point.row() - previous.row()) + Math.abs(point.column() - previous.column()),
                    "consecutive cells must be neighbours on the serpentine path");
        }
        if (index == 0) return;   // nobody lands on the start by moving forward

        Game game = new Game(Content.load(), new Game.Setup(Role.SCARER, index, Rules.CLASSIC));
        Player mover = game.getPlayer(), rival = game.getOpponent();
        Board board = game.getBoard();
        mover.setPosition(index - 1);
        mover.setEnergy(500);
        rival.setPosition(0);
        int stationsBefore = board.getStationedMonsters().stream().mapToInt(Player::getEnergy).sum();
        int deckBefore = board.cardsRemaining();
        int stationBefore = board.getCellByIndex(index) instanceof MonsterCell m ? m.getCellMonster().getEnergy() : 0;
        List<GameEvent> events = new ArrayList<>();
        new Effects(game.getRules(), board, mover, rival, events).advance(1);

        assertEquals(MOVE, events.get(0).kind());
        assertEquals(index, events.get(0).after());
        Cell tile = board.getCellByIndex(index);
        if (tile instanceof TransportCell transport) {
            int target = index + transport.getEffect();
            assertTrue(events.stream().anyMatch(e -> e.kind() == TRANSPORT && e.before() == index && e.after() == target),
                    "transport to " + target);
            assertNotEquals(index, mover.getPosition());
            if (tile instanceof ContaminationSock) {
                assertTrue(transport.getEffect() < 0, "socks slide back");
                assertTrue(events.stream().anyMatch(e -> e.kind() == LOSS && e.detail().equals(tile.getName())));
            } else {
                assertTrue(transport.getEffect() > 0, "belts carry forward");
            }
            return;
        }
        if (tile instanceof CardCell) {
            // A drawn card may itself move a racer (reset or swap), so only the draw is checked here.
            assertEquals(deckBefore - 1, board.cardsRemaining());
            assertEquals(1, events.stream().filter(e -> e.kind() == DRAW).count());
            return;
        }
        assertEquals(index, mover.getPosition());
        assertEquals(List.of(mover), board.occupants(index));
        if (tile instanceof DoorCell door) {
            assertTrue(board.isActivated(index), "a resolved door is spent");
            long expected = door.getRole() == mover.getRole() ? 500 + mover.getMonster().reward(door.getEnergy(), game.getRules())
                    : Math.max(0, 500 - door.getEnergy());
            assertEquals(expected, mover.getEnergy());
            assertEquals(1, events.stream().filter(e -> e.kind() == DOOR).count());
        } else if (tile instanceof MonsterCell station) {
            assertTrue(events.stream().anyMatch(e -> e.kind() == ENCOUNTER && e.detail().equals(station.getCellMonster().getName())));
            if (station.getCellMonster().getRole() == mover.getRole())
                assertTrue(events.stream().anyMatch(e -> e.kind() == POWER && e.detail().equals("Ally encounter")));
            else {
                // A rival station takes everything above its own balance.
                assertEquals(Math.min(500, stationBefore), mover.getEnergy());
                assertEquals(stationsBefore + Math.max(0, 500 - stationBefore),
                        board.getStationedMonsters().stream().mapToInt(Player::getEnergy).sum());
            }
        } else {
            assertEquals(Cell.class, tile.getClass());
            assertEquals(1, events.size(), "a plain corridor only records the move");
            assertEquals(500, mover.getEnergy());
        }
    }
}
