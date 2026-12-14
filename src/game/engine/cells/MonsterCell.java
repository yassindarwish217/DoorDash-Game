package game.engine.cells;

import game.engine.Player;

public final class MonsterCell extends Cell {
    private final Player station;

    public MonsterCell(Player station) {
        super(station.getName());
        this.station = station;
    }

    public Player getCellMonster() { return station; }
}
