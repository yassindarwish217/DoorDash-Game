package game.ai;

import game.engine.Game;

import java.util.SplittableRandom;

/**
 * A computer opponent for one seat of one match. It never touches the live game while thinking:
 * {@link #prepare(Game)} takes a {@link Game#planningCopy planning copy}, whose dice and undrawn card
 * order come from this player's own seeded decision stream, and returns a {@link Decision} that can
 * run on any thread. The caller submits the answer as an ordinary command, so the engine checks it
 * exactly like a human's input. Two players built with the same difficulty, seed and budget make the
 * same decisions in the same visible situations.
 */
public abstract class ComputerPlayer {
    private final Difficulty difficulty;
    private final SplittableRandom stream;
    final Budget budget;

    ComputerPlayer(Difficulty difficulty, long seed, Budget budget) {
        this.difficulty = difficulty;
        this.stream = new SplittableRandom(seed);
        this.budget = java.util.Objects.requireNonNull(budget);
    }

    public static ComputerPlayer create(Difficulty difficulty, long seed) {
        return create(difficulty, seed, Budget.STANDARD);
    }

    public static ComputerPlayer create(Difficulty difficulty, long seed, Budget budget) {
        switch (difficulty) {
            case EASY: return new EasyPlayer(seed, budget);
            case MEDIUM: return new MediumPlayer(seed, budget);
            default: return new HardPlayer(seed, budget);
        }
    }

    public final Difficulty difficulty() { return difficulty; }
    public final Budget budget() { return budget; }

    /**
     * Captures the visible state now. Call it on the thread that owns the game; the returned decision
     * holds only a private copy and may then run anywhere.
     */
    public final Decision prepare(Game game) {
        if (game.getWinner() != null) throw new IllegalStateException("Game over");
        return new Decision(this, game.planningCopy(stream.nextLong()), stream.nextLong());
    }

    /**
     * Advances the decision stream past decisions this seat already made, as if {@link #prepare} had
     * been called that many times. A restored match calls it with the saved count so the next
     * decision draws exactly the planning seeds the uninterrupted match would have used.
     */
    public final void skip(int decisions) {
        if (decisions < 0) throw new IllegalArgumentException("Negative decision count");
        for (int i = 0; i < decisions; i++) {
            stream.nextLong();
            stream.nextLong();
        }
    }

    /** Prepares and decides on the calling thread. */
    public final Game.Action choose(Game game) { return prepare(game).decide(); }

    /** Chooses a legal action for the current player of the planning copy. */
    abstract Game.Action decide(Game view, SplittableRandom random, Decision control);
}
