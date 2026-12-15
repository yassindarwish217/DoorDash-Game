package game.engine;

/**
 * Immutable, ordered fact. Values are positions, balances, dice or remaining
 * durations according to kind. Subject is a unique CSV name within the game.
 */
public record GameEvent(Kind kind, String subject, int before, int after, String detail) {
    public enum Kind {
        ROLL, CHOICE, MOVE, TRANSPORT, BLOCKED, DOOR, ENCOUNTER, DRAW, HOLD, PLAY, TRADE, RESHUFFLE,
        REWARD, RECHARGE, LOSS, PAYMENT, TRANSFER, POWER, SHIELD, BLOCK, FREEZE,
        SKIP, SPEED, CONFUSION, SWAP, RESET, TURN, WIN
    }
}
