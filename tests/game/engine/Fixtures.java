package game.engine;

/** Test-only access to engine state, for building positions that are slow to reach by play. */
public final class Fixtures {
    private Fixtures() {}

    public static void place(Player p, int cell) { p.setPosition(cell); }
    public static void energy(Player p, int value) { p.setEnergy(value); }
    public static void frozen(Player p, boolean value) { p.setFrozen(value); }
    public static void shielded(Player p, boolean value) { p.shielded = value; }
    public static void activate(Game game, int cell) { game.getBoard().activate(cell); }

    /** The die the current player will roll next, read from an independent snapshot (tests only). */
    public static int nextDie(Game game) {
        Game copy = game.snapshot().restore();
        copy.getCurrent().setFrozen(false);
        copy.getCurrent().setPosition(10);
        copy.getCurrent().setEnergy(0);
        return copy.playTurn().events().get(0).after();
    }
}
