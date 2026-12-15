package game.ai;

/**
 * Work limit for one decision. {@code samples} and {@code rolloutTurns} bound the work exactly, so a
 * decision with no time limit is fully deterministic; {@code maxMillis} is a safety limit on wall time
 * for the desktop game, after which Hard answers with the Medium choice.
 *
 * @param samples      sampled futures played out for each option (Hard only)
 * @param rolloutTurns individual turns each sampled future may last before it is scored by the race model
 * @param maxMillis    wall-clock limit per decision, or 0 for none
 */
public record Budget(int samples, int rolloutTurns, long maxMillis) {
    /** Deterministic budget used by the simulator and tests. */
    public static final Budget STANDARD = new Budget(400, 120, 0);
    /** The desktop game: the same work, but never more than 1.5 seconds of thinking. */
    public static final Budget INTERACTIVE = new Budget(400, 120, 1500);

    public Budget {
        if (samples < 1 || rolloutTurns < 1 || maxMillis < 0) throw new IllegalArgumentException("Bad budget");
    }
}
