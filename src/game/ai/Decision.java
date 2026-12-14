package game.ai;

import game.engine.Game;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * One pending computer decision on a private planning copy. {@link #decide()} may run on a worker
 * thread; {@link #cancel()} may be called from any thread and makes a running search stop at its next
 * check. Every outcome is a legal action for the captured state: if the search fails, is cancelled or
 * runs out of time it answers with a cheaper choice, and in the worst case with {@link #fallback}.
 */
public final class Decision {
    private final ComputerPlayer player;
    private final Game view;
    private final long seed;
    private final AtomicBoolean cancelled = new AtomicBoolean();
    private long deadline;
    private volatile long elapsedNanos;
    private volatile int samples;
    private volatile boolean fellBack;

    Decision(ComputerPlayer player, Game view, long seed) {
        this.player = player;
        this.view = view;
        this.seed = seed;
    }

    /** Always legal when the game is not over: settle a pending choice with MOVE, otherwise ROLL. */
    public static Game.Action fallback(Game game) {
        return game.getChoice() != null ? Game.Action.MOVE : Game.Action.ROLL;
    }

    public Game.Action decide() {
        long start = System.nanoTime();
        long limit = player.budget.maxMillis();
        deadline = limit == 0 ? Long.MAX_VALUE : start + limit * 1_000_000L;
        Game.Action action;
        try {
            action = player.decide(view, new java.util.SplittableRandom(seed), this);
        } catch (RuntimeException failure) {
            fellBack = true;
            action = fallback(view);
        }
        if (action == null || !view.can(action)) {
            fellBack = true;
            action = fallback(view);
        }
        elapsedNanos = System.nanoTime() - start;
        return action;
    }

    public void cancel() { cancelled.set(true); }
    public boolean isCancelled() { return cancelled.get(); }

    /** True once cancelled or past the time limit; searches check this between samples. */
    boolean shouldStop() { return cancelled.get() || System.nanoTime() > deadline; }

    void countSample() { samples++; }
    void markStopped() { fellBack = true; }

    public Difficulty difficulty() { return player.difficulty(); }
    /** Wall time of the last {@link #decide()} call. */
    public long elapsedNanos() { return elapsedNanos; }
    /** Sampled futures completed per option (Hard only). */
    public int samples() { return samples; }
    /** True when the search was cut short (cancelled or out of time) or failed and a cheaper rule answered. */
    public boolean fellBack() { return fellBack; }
}
