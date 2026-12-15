package game.sim;

import game.ai.ComputerPlayer;
import game.ai.Difficulty;
import game.engine.ComputerPolicy;
import game.engine.Game;

import java.util.Locale;

/**
 * Decision rule for one seat in a headless match. Strategies see only the public game state and
 * submit ordinary engine commands, so they cannot bend any rule.
 */
public interface Strategy {
    Game.Action choose(Game game);

    String name();

    /**
     * The decider for one seat of one match. Stateless strategies return themselves; computer
     * players return a fresh instance whose decision stream is derived from the seat and match seed
     * through a salted mix, so it never coincides with the match's own dice or deck streams.
     */
    default Strategy forMatch(long matchSeed, int seat) { return this; }

    /** The desktop computer opponent's policy. */
    Strategy CPU = named("CPU", ComputerPolicy::choose);

    /** The Goal 02 computer: buys only with enough left over to win, never brakes. */
    Strategy ORIGINAL_CPU = named("ORIGINAL_CPU", ComputerPolicy::original);

    /** Never buys a power and always takes the full move: no decisions at all. */
    Strategy ROLL_ONLY = named("ROLL_ONLY", game -> game.getChoice() != null ? Game.Action.MOVE : Game.Action.ROLL);

    /** Buys a power on every turn it is legal, an upper bound on spending; otherwise like CPU. */
    Strategy EAGER = named("EAGER", game -> game.can(Game.Action.POWER) ? Game.Action.POWER : ComputerPolicy.choose(game));

    /** The CPU's power rule, but always the full move: measures what the brake decision is worth. */
    Strategy NO_BRAKE = named("NO_BRAKE", game -> game.getChoice() != null ? Game.Action.MOVE : ComputerPolicy.choose(game));

    /** The Goal 04 computer players. */
    Strategy EASY = computer(Difficulty.EASY);
    Strategy MEDIUM = computer(Difficulty.MEDIUM);
    Strategy HARD = computer(Difficulty.HARD);

    static Strategy computer(Difficulty difficulty) {
        return new Strategy() {
            @Override public Game.Action choose(Game game) { throw new IllegalStateException("Use forMatch first"); }
            @Override public String name() { return difficulty.name(); }
            @Override public String toString() { return name(); }
            @Override public Strategy forMatch(long matchSeed, int seat) {
                long seed = Long.rotateLeft(matchSeed, 21) ^ 0x9E3779B97F4A7C15L * (2L * seat + 1)
                        ^ 0xD1B54A32D192ED03L * (difficulty.ordinal() + 1);
                ComputerPlayer player = ComputerPlayer.create(difficulty, seed);
                return named(name(), player::choose);
            }
        };
    }

    static Strategy named(String name, java.util.function.Function<Game, Game.Action> rule) {
        return new Strategy() {
            @Override public Game.Action choose(Game game) { return rule.apply(game); }
            @Override public String name() { return name; }
            @Override public String toString() { return name; }
        };
    }

    static Strategy parse(String name) {
        switch (name.toUpperCase(Locale.ROOT)) {
            case "CPU": return CPU;
            case "ROLL_ONLY": return ROLL_ONLY;
            case "EAGER": return EAGER;
            case "NO_BRAKE": return NO_BRAKE;
            case "ORIGINAL_CPU": return ORIGINAL_CPU;
            case "EASY": return EASY;
            case "MEDIUM": return MEDIUM;
            case "HARD": return HARD;
            default: throw new IllegalArgumentException("Unknown strategy " + name
                    + " (CPU, ORIGINAL_CPU, ROLL_ONLY, EAGER, NO_BRAKE, EASY, MEDIUM, HARD)");
        }
    }
}
