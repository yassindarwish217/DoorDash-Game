package game.engine;

public enum Role {
    SCARER, LAUGHER;

    public Role opposite() { return this == SCARER ? LAUGHER : SCARER; }
}
