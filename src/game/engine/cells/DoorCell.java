package game.engine.cells;

import game.engine.Role;

public final class DoorCell extends Cell {
    private final Role role;
    private final int energy;

    public DoorCell(String name, Role role, int energy) {
        super(name);
        this.role = role;
        this.energy = energy;
    }

    public Role getRole() { return role; }
    public int getEnergy() { return energy; }
}
