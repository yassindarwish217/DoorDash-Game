package game.engine.monsters;

import game.engine.*;

public final class Dasher extends Monster {
    public Dasher(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override public MonsterClass type() { return MonsterClass.DASHER; }

    @Override
    public int distance(int dice, boolean powered, Rules rules) {
        return (powered ? rules.dasherBoostMoves() : rules.dasherMoves()).forDie(dice);
    }

    @Override
    public void activate(Effects effects) { effects.speed(effects.rules().dasherBoostDuration()); }
}
