package game.engine;

import game.engine.cells.*;
import game.engine.dataloader.DataLoader;
import game.engine.monsters.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static game.engine.GameEvent.Kind.*;
import static game.engine.RegressionTest.with;
import static game.engine.Role.*;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private final List<GameEvent> events = new ArrayList<>();

    private Effects effects(Game game) {
        return new Effects(game.getRules(), game.getBoard(), game.getPlayer(), game.getOpponent(), events);
    }

    @Test void everyCoordinateAndTile() throws Exception {
        Board board = new Game(SCARER, 0).getBoard();
        for (int i = 0; i < 100; i++) {
            var point = Board.coordinate(i);
            assertEquals(i / 10, point.row());
            assertEquals(i / 10 % 2 == 0 ? i % 10 : 9 - i % 10, point.column());
            assertEquals(i, Board.index(point.row(), point.column()));
            Cell tile = board.getCellByIndex(i);
            if (i % 2 == 1) assertInstanceOf(DoorCell.class, tile);
            else if (Constants.CARD_CELL_INDICES.contains(i)) assertInstanceOf(CardCell.class, tile);
            else if (Constants.CONVEYOR_CELL_INDICES.contains(i)) assertInstanceOf(ConveyorBelt.class, tile);
            else if (Constants.SOCK_CELL_INDICES.contains(i)) assertInstanceOf(ContaminationSock.class, tile);
            else if (Constants.MONSTER_CELL_INDICES.contains(i))
                assertEquals(i, ((MonsterCell) tile).getCellMonster().getPosition());
            else assertEquals(Cell.class, tile.getClass());
        }
        assertThrows(IndexOutOfBoundsException.class, () -> Board.coordinate(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> Board.coordinate(100));
        assertThrows(IndexOutOfBoundsException.class, () -> Board.index(0, 10));
        assertThrows(IndexOutOfBoundsException.class, () -> Board.index(-1, 0));
    }

    @Test void doorRewardsOnlyMatchingStationsAndOnlyOnce() throws Exception {
        Game game = with(Dynamo.class);
        Board board = game.getBoard();
        Player p = game.getPlayer();
        var stations = board.getStationedMonsters();
        List<Integer> before = stations.stream().map(Player::getEnergy).toList();
        effects(game).roll(1);
        assertEquals(540, p.getEnergy());
        assertTrue(board.isActivated(1));
        for (int i = 0; i < stations.size(); i++) {
            Player station = stations.get(i);
            long bonus = station.getRole() == SCARER ? station.getMonster().reward(120, Rules.ORIGINAL) : 0;
            assertEquals(before.get(i) + bonus, station.getEnergy());
        }
        p.setPosition(0);
        effects(game).roll(1);
        assertEquals(540, p.getEnergy());
    }

    @Test void shieldBlocksDoorAndLeavesItFresh() throws Exception {
        Game game = with(Dynamo.class);
        Player p = game.getPlayer();
        p.shielded = true;
        effects(game).roll(3);
        assertFalse(p.isShielded());
        assertFalse(game.getBoard().isActivated(3));
        assertEquals(300, p.getEnergy());
        p.setPosition(0);
        effects(game).roll(3);
        assertTrue(game.getBoard().isActivated(3));
        assertEquals(210, p.getEnergy());
    }

    @Test void beltResolvesDoorAndSockResolvesCorridor() throws Exception {
        Game game = with(Dynamo.class);
        Player p = game.getPlayer();
        effects(game).roll(6);
        assertEquals(31, p.getPosition());
        assertTrue(game.getBoard().isActivated(31));
        assertEquals(200, p.getEnergy());
        assertEquals(List.of(ROLL, MOVE, TRANSPORT, LOSS), events.stream().limit(4).map(GameEvent::kind).toList());
        effects(game).roll(1);
        assertEquals(26, p.getPosition());
        assertEquals(100, p.getEnergy());
        assertEquals(Cell.class, game.getBoard().getCellByIndex(26).getClass());
    }

    @Test void blockedTransportDoesNotSpendEnergyOrSpeed() throws Exception {
        Game game = with(Dasher.class);
        Player p = game.getPlayer();
        p.setPosition(29);
        p.speedTurns = 2;
        game.getOpponent().setPosition(26);
        effects(game).roll(1);
        assertEquals(List.of(ROLL, BLOCKED), events.stream().map(GameEvent::kind).toList());
        assertEquals(29, p.getPosition());
        assertEquals(p.getMonster().getEnergy(), p.getEnergy());
        assertEquals(2, p.getSpeedTurns());
    }

    @Test void transportCycleStopsBeforeMovement() throws Exception {
        Game game = with(Dynamo.class);
        var cells = DataLoader.readCells();
        cells.add(0, new ConveyorBelt("Loop", 26));
        cells.add(1, new ContaminationSock("Loop back", -26));
        Board board = new Board(cells, DataLoader.readCards(), game.getBoard().getStationedMonsters(),
                game.getPlayer(), game.getOpponent(), new MatchRandom(0));
        new Effects(game.getRules(), board, game.getPlayer(), game.getOpponent(), events).roll(6);
        assertEquals(BLOCKED, events.get(1).kind());
        assertEquals(300, game.getPlayer().getEnergy());
        assertEquals(0, game.getPlayer().getPosition());
    }

    @Test void beltCanChainThroughContaminationToCard() throws Exception {
        Game game = with(Dynamo.class);
        var tiles = DataLoader.readCells();
        tiles.set(50, new ConveyorBelt("Belt to sock", 26));
        tiles.set(51, new ContaminationSock("Sock to card", -4));
        Board board = new Board(tiles, DataLoader.readCards(), game.getBoard().getStationedMonsters(),
                game.getPlayer(), game.getOpponent(), new MatchRandom(11));
        new Effects(game.getRules(), board, game.getPlayer(), game.getOpponent(), events).roll(6);
        assertEquals(List.of(ROLL, MOVE, TRANSPORT, TRANSPORT, LOSS, DRAW),
                events.stream().limit(6).map(GameEvent::kind).toList());
        assertEquals(23, board.cardsRemaining());
        assertEquals(200, events.get(4).after());
        assertEquals(28, events.get(3).after());
    }

    @Test void blockedRollEndsTurnWithoutTriggeringOccupiedCard() throws Exception {
        Game game = with(Dynamo.class);
        int roll = game.snapshot().restore().playTurn().events().get(0).after();
        game.getPlayer().setPosition(12 - roll);
        game.getOpponent().setPosition(12);
        Game.Command command = game.command(Game.Action.ROLL);
        var result = game.submit(command);
        assertEquals(List.of(ROLL, BLOCKED, TURN), result.events().stream().map(GameEvent::kind).toList());
        assertEquals(24, game.getBoard().cardsRemaining());
        assertEquals(12 - roll, game.getPlayer().getPosition());
        assertEquals(Game.Rejection.STALE_TURN, game.submit(command).rejection());
        assertSame(game.getOpponent(), game.getCurrent());
    }

    @Test void allyEncounterIsFreeAndEnemySwapConserves() throws Exception {
        Game game = with(Dynamo.class);
        var stations = game.getBoard().getStationedMonsters();
        Player ally = stations.stream().filter(p -> p.getRole() == SCARER).findFirst().orElseThrow();
        Player enemy = stations.stream().filter(p -> p.getRole() == LAUGHER).findFirst().orElseThrow();
        Player p = game.getPlayer();
        p.setPosition(ally.getPosition() - 1);
        effects(game).roll(1);
        assertTrue(game.getOpponent().isFrozen());
        assertEquals(300, p.getEnergy());
        int before = enemy.getEnergy();
        p.setPosition(enemy.getPosition() - 1);
        p.shielded = true;
        effects(game).roll(1);
        assertEquals(300, p.getEnergy());
        assertEquals(before, enemy.getEnergy());
        p.setPosition(enemy.getPosition() - 1);
        effects(game).roll(1);
        assertEquals(before, p.getEnergy());
        assertEquals(300, enemy.getEnergy());
    }

    @ParameterizedTest
    @ValueSource(classes = {Dasher.class, Dynamo.class, MultiTasker.class, Schemer.class})
    void canStopAtFinishThenLeaveWhenUnderfunded(Class<? extends Monster> type) throws Exception {
        Game game = with(type);
        Player p = game.getPlayer();
        p.setPosition(98);
        p.setEnergy(0);
        effects(game).roll(6);
        assertTrue(p.atFinish());
        assertNull(game.getWinner());
        effects(game).roll(2);
        assertFalse(p.atFinish());
        p.setPosition(98);
        p.setEnergy(1200);
        effects(game).roll(6);
        assertSame(p, game.getWinner());
    }

    @Test void zeroStepDoesNotRepeatCard() throws Exception {
        Game game = with(MultiTasker.class);
        game.getPlayer().setPosition(4);
        effects(game).roll(1);
        assertEquals(24, game.getBoard().cardsRemaining());
        assertEquals(4, game.getPlayer().getPosition());
    }
}
