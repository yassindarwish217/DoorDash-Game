package game.engine.cells;

public abstract class TransportCell extends Cell {
    private final int effect;

    protected TransportCell(String name, int effect) {
        super(name);
        this.effect = effect;
    }

    public int getEffect() { return effect; }
}
