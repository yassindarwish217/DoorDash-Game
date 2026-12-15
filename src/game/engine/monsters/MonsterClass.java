package game.engine.monsters;

import game.engine.Role;

/** The four class archetypes named in monsters.csv. */
public enum MonsterClass {
    DASHER, DYNAMO, MULTITASKER, SCHEMER;

    /** Builds a definition of this class, used by the CSV loader and controlled experiments. */
    public Monster create(String name, String description, Role role, int energy) {
        switch (this) {
            case DASHER: return new Dasher(name, description, role, energy);
            case DYNAMO: return new Dynamo(name, description, role, energy);
            case MULTITASKER: return new MultiTasker(name, description, role, energy);
            default: return new Schemer(name, description, role, energy);
        }
    }

    public String displayName() {
        return this == MULTITASKER ? "MultiTasker" : name().charAt(0) + name().substring(1).toLowerCase();
    }
}
