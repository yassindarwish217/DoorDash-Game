package game.sim;

import game.ai.Budget;
import game.ai.ComputerPlayer;
import game.ai.Decision;
import game.ai.Difficulty;
import game.engine.Content;
import game.engine.Game;
import game.engine.Role;
import game.engine.Rules;

import java.io.IOException;
import java.util.*;

/**
 * Measures how long each difficulty takes per decision, on one thread, with the deterministic
 * standard budget. Every level plays the first seat against Medium for the given seeds. Timings
 * depend on the machine, so they are printed rather than written into balance summaries.
 * <pre>java -cp target/classes game.sim.DecisionTiming 200 1000001</pre>
 */
public final class DecisionTiming {
    private DecisionTiming() {}

    public static void main(String[] args) throws IOException {
        int games = args.length > 0 ? Integer.parseInt(args[0]) : 100;
        long seed = args.length > 1 ? Long.parseLong(args[1]) : 1_000_001L;
        Content content = Content.load();
        System.out.println("difficulty | decisions | searched | mean ms | p50 ms | p95 ms | p99 ms | max ms | stopped early");
        for (Difficulty level : Difficulty.values()) {
            List<Long> all = new ArrayList<>();
            int searched = 0, stopped = 0;
            for (int g = 0; g < games; g++) {
                Role side = g % 2 == 0 ? Role.SCARER : Role.LAUGHER;
                Game game = new Game(content, new Game.Setup(side, seed + g, Rules.CLASSIC));
                ComputerPlayer focus = ComputerPlayer.create(level, seed + g, Budget.STANDARD);
                ComputerPlayer rival = ComputerPlayer.create(Difficulty.MEDIUM, ~(seed + g), Budget.STANDARD);
                while (game.getWinner() == null && game.getTurnNumber() <= 1000) {
                    boolean mine = game.getCurrent() == game.getPlayer();
                    Decision decision = (mine ? focus : rival).prepare(game);
                    Game.Action action = decision.decide();
                    if (mine) {
                        all.add(decision.elapsedNanos());
                        if (decision.samples() > 0) searched++;
                        if (decision.fellBack()) stopped++;
                    }
                    game.submit(game.command(action));
                }
            }
            Collections.sort(all);
            double mean = all.stream().mapToLong(Long::longValue).average().orElse(0) / 1e6;
            System.out.printf(Locale.ROOT, "%s | %d | %d | %.3f | %.3f | %.3f | %.3f | %.3f | %d%n", level, all.size(),
                    searched, mean, pct(all, 50), pct(all, 95), pct(all, 99), all.get(all.size() - 1) / 1e6, stopped);
        }
    }

    private static double pct(List<Long> sorted, int p) {
        return sorted.get(Math.min(sorted.size() - 1, (int) Math.ceil(p / 100.0 * sorted.size()) - 1)) / 1e6;
    }
}
