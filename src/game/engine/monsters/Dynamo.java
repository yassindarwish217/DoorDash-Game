package game.engine.monsters;

import game.engine.*;

public final class Dynamo extends Monster {
    public Dynamo(String name, String description, Role role, int energy) {
        super(name, description, role, energy);
    }

    @Override public MonsterClass type() { return MonsterClass.DYNAMO; }

    @Override
    public long reward(int base, Rules rules) { return (long) base * rules.dynamoGainPercent() / 100; }

    @Override
    public void activate(Effects effects) { effects.freeze(); }
}
