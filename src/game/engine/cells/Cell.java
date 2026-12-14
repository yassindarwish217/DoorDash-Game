package game.engine.cells;

/** Immutable tile. Active token occupancy is derived from the two player positions. */
public class Cell {
    private final String name;

    public Cell(String name) { this.name = name; }
    public String getName() { return name; }
}
