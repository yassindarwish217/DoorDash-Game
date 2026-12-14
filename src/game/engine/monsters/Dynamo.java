package game.engine.monsters;

import game.engine.*;

public final class Dynamo extends Monster {
    public Dynamo(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override
    public long reward(int base) { return 2L * base; }

    @Override
    public void activate(Effects effects) { effects.freeze(); }
}
