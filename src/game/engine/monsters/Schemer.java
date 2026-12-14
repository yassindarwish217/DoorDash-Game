package game.engine.monsters;

import game.engine.*;

public final class Schemer extends Monster {
    public Schemer(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override public MonsterClass type() { return MonsterClass.SCHEMER; }

    @Override
    public long reward(int base, Rules rules) { return (long) base + rules.schemerGainBonus(); }

    @Override
    public void activate(Effects effects) { effects.chainSteal(); }
}
