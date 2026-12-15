package game.ai;

import game.engine.Game;
import game.engine.Player;

import java.util.List;
import java.util.SplittableRandom;

/**
 * Hard: sampled lookahead (determinized Monte Carlo) over the real engine.
 *
 * <p>For each legal option (move or brake; power, play, trade or roll) Hard plays {@code samples} futures to
 * the end of the match, or for {@code rolloutTurns} individual turns, on planning copies. Each future
 * draws its own dice and card order from Hard's decision stream; all options share the same futures
 * (common random numbers), so the comparison measures the decision rather than the luck. Both monsters
 * play Medium inside a future, so the rival's class, threats and counterplay all act through the real
 * rules over many turns. A finished future scores 1 or 0; an unfinished one scores the race model's
 * win chance. Hard keeps the option with the higher average and falls back to the Medium choice on a
 * tie, when stopped before 8 futures, or when cancelled.
 *
 * <p>An immediate win is taken without searching. Cost: options x samples x the turns left in the
 * match; with the standard budget up to three paired comparisons, each up to 400 samples of 120 turns.
 */
final class HardPlayer extends ComputerPlayer {
    static final int MIN_SAMPLES = 8;
    /**
     * Standard errors by which the alternative must beat Medium's choice. Many options are near ties,
     * and picking whichever looked better in a small sample (the winner's curse) lost to Medium.
     */
    static final double CONFIDENCE = 2;

    HardPlayer(long seed, Budget budget) { super(Difficulty.HARD, seed, budget); }

    @Override
    Game.Action decide(Game view, SplittableRandom random, Decision control) {
        List<Game.Action> options;
        if (view.getChoice() != null) options = List.of(Game.Action.MOVE, Game.Action.BRAKE);
        else if (view.can(Game.Action.PLAY_CARD))
            options = java.util.Arrays.stream(Game.Action.values()).filter(view::can).toList();
        else if (view.can(Game.Action.POWER)) options = List.of(Game.Action.ROLL, Game.Action.POWER);
        else return Game.Action.ROLL;
        boolean firstSeat = view.getCurrent() == view.getPlayer();

        Game.Action prior = MediumPlayer.policy(view);
        if (view.getChoice() != null) {   // moving is deterministic: take a winning stop at once
            for (Game.Action option : options) {
                Game copy = view.snapshot().restore();
                copy.submit(copy.command(option));
                if (copy.getWinner() != null && copy.getWinner() == seat(copy, firstSeat)) return option;
            }
        }

        Game.Action best = prior;
        double gain = 0;
        for (Game.Action option : options) {
            if (control.shouldStop()) {
                control.markStopped();
                break;
            }
            if (option == prior) continue;
            double score = compare(view, firstSeat, random, control, prior, option);
            if (score > gain) {
                best = option;
                gain = score;
            }
        }
        return best;
    }

    private double compare(Game view, boolean firstSeat, SplittableRandom random, Decision control,
                           Game.Action prior, Game.Action other) {
        // Paired comparison on common futures: d = outcome(other) - outcome(prior) in each future.
        double sum = 0, squares = 0;
        int n = 0;
        while (n < budget.samples() && !control.shouldStop()) {
            long future = random.nextLong();
            double d = outcome(view, other, future, firstSeat) - outcome(view, prior, future, firstSeat);
            sum += d;
            squares += d * d;
            n++;
            control.countSample();
        }
        if (n < budget.samples()) control.markStopped();
        if (n < MIN_SAMPLES) return 0;
        double mean = sum / n;
        double error = Math.sqrt(Math.max(0, squares / n - mean * mean) / (n - 1));
        return mean > CONFIDENCE * error && mean > 0 ? mean : 0;
    }

    private double outcome(Game view, Game.Action option, long future, boolean firstSeat) {
        Game copy = view.planningCopy(future);
        copy.submit(copy.command(option));
        return playout(copy, firstSeat, budget.rolloutTurns());
    }

    private static Player seat(Game game, boolean firstSeat) { return firstSeat ? game.getPlayer() : game.getOpponent(); }

    /** Plays Medium for both monsters and scores the future for the deciding seat. */
    static double playout(Game game, boolean firstSeat, int turns) {
        int stop = game.getTurnNumber() + turns;
        while (game.getWinner() == null && game.getTurnNumber() < stop) {
            Game.Result result = game.submit(game.command(MediumPlayer.policy(game)));
            if (!result.accepted()) throw new IllegalStateException("Playout chose an illegal action: " + result.rejection());
        }
        Player me = seat(game, firstSeat);
        if (game.getWinner() != null) return game.getWinner() == me ? 1 : 0;
        Player rival = me == game.getPlayer() ? game.getOpponent() : game.getPlayer();
        return new Evaluation(game).winChance(Evaluation.Side.of(me), Evaluation.Side.of(rival), game.getCurrent() == me);
    }
}
