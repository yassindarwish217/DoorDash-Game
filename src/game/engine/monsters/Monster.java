package game.engine.monsters;

import game.engine.Effects;
import game.engine.Role;

/** Immutable CSV definition and class rules. Match state belongs to Player. */
public abstract class Monster {
    private final String name;
    private final String description;
    private final Role role;
    private final int energy;

    protected Monster(String name, String description, Role role, int energy) {
        if (energy < 0) throw new IllegalArgumentException("Negative initial energy");
        this.name = name;
        this.description = description;
        this.role = role;
        this.energy = energy;
    }

    public final String getName() { return name; }
    public final String getDescription() { return description; }
    public final Role getRole() { return role; }
    public final int getEnergy() { return energy; }

    public int distance(int dice, boolean powered) { return dice; }
    public long reward(int base) { return base; }
    public abstract void activate(Effects effects);
}
