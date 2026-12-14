package game.engine.monsters;

import game.engine.*;

public final class Schemer extends Monster {
    public Schemer(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override
    public long reward(int base) { return (long) base + Constants.SCHEMER_STEAL; }

    @Override
    public void activate(Effects effects) { effects.chainSteal(); }
}
