package game.sim;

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
            default: throw new IllegalArgumentException("Unknown strategy " + name + " (CPU, ORIGINAL_CPU, ROLL_ONLY, EAGER, NO_BRAKE)");
        }
    }
}
