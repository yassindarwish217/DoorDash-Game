package game.engine.monsters;

import game.engine.*;

public final class Dasher extends Monster {
    public Dasher(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override
    public int distance(int dice, boolean powered) { return dice * (powered ? 3 : 2); }

    @Override
    public void activate(Effects effects) { effects.speed(3); }
}
