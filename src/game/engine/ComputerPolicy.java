package game.engine;

/** Original spending threshold, shared by JavaFX and headless callers. */
public final class ComputerPolicy {
    private ComputerPolicy() {}

    public static Game.Action choose(Game game) {
        if (game.getWinner() != null) throw new IllegalStateException("Game over");
        return game.can(Game.Action.POWER)
                && game.getCurrent().getEnergy() >= Constants.POWERUP_COST + Constants.WINNING_ENERGY
                ? Game.Action.POWER : Game.Action.ROLL;
    }
}
