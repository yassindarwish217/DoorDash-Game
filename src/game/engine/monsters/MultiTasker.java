package game.engine.monsters;

import game.engine.*;

public final class MultiTasker extends Monster {
    public MultiTasker(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override public MonsterClass type() { return MonsterClass.MULTITASKER; }

    @Override
    public int distance(int dice, boolean powered, Rules rules) { return powered ? dice : rules.multitaskerMoves().forDie(dice); }

    @Override
    public long reward(int base, Rules rules) { return (long) base + rules.multitaskerGainBonus(); }

    @Override
    public void activate(Effects effects) { effects.speed(effects.rules().multitaskerBoostDuration()); }
}
