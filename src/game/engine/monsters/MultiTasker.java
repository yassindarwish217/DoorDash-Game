package game.engine.monsters;

import game.engine.*;

public final class MultiTasker extends Monster {
    public MultiTasker(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override
    public int distance(int dice, boolean powered) { return powered ? dice : dice / 2; }

    @Override
    public long reward(int base) { return (long) base + Constants.MULTITASKER_BONUS; }

    @Override
    public void activate(Effects effects) { effects.speed(2); }
}
