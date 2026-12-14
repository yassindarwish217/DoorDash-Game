package game.sim;

import game.engine.Content;
import game.engine.Game;
import game.engine.Role;
import game.engine.Rules;
import game.engine.monsters.Monster;
import game.engine.monsters.MonsterClass;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

/**
 * A reproducible batch of matches. Every block uses one seed for every configuration it contains,
 * and every configuration is played twice with the seats swapped (a pair). The list of matches
 * depends only on the configuration, never on results, so nothing can be selected after the fact.
 *
 * <ul>
 *   <li>MATRIX: each block plays every team pairing of classes the roster allows, both seat orders.</li>
 *   <li>SAMPLED: each block picks monsters exactly like the desktop game, both seat orders.</li>
 * </ul>
 * Roster STANDARD uses monsters.csv. MIRRORED moves every monster to the other team, which lets a
 * class be measured on the team the CSV never gives it. BOTH runs the two rosters side by side.
 */
public record Experiment(String label, Rules rules, Design design, Roster roster, int blocks, long seedBase,
                         Strategy strategy, Strategy versus, int maxTurns) {
    public enum Design { MATRIX, SAMPLED }
    public enum Roster { STANDARD, MIRRORED, BOTH }

    public Experiment {
        if (blocks < 1) throw new IllegalArgumentException("blocks must be positive");
        if (maxTurns < 1) throw new IllegalArgumentException("maxTurns must be positive");
    }

    /** One scheduled match. focusSeat is the seat playing {@code strategy} in a versus run, otherwise 0. */
    record Scheduled(int id, int pair, String rosterName, Content content, Game.Setup setup, int focusSeat) {}

    List<Scheduled> schedule(Content base) {
        List<Scheduled> games = new ArrayList<>();
        List<String> names = new ArrayList<>();
        List<Content> contents = new ArrayList<>();
        if (roster != Roster.MIRRORED) { names.add("standard"); contents.add(base); }
        if (roster != Roster.STANDARD) { names.add("mirrored"); contents.add(base.mirroredRoster()); }
        int pair = 0;
        for (int block = 0; block < blocks; block++) {
            long seed = seedBase + block;
            for (int r = 0; r < contents.size(); r++) {
                List<MonsterClass[]> pairings = design == Design.SAMPLED
                        ? List.<MonsterClass[]>of(new MonsterClass[2]) : pairings(contents.get(r));
                for (MonsterClass[] pairing : pairings) {
                    // Without a versus strategy one pass; with one, the focus strategy plays each team.
                    for (Role focusTeam : versus == null ? new Role[]{null} : Role.values()) {
                        for (Role side : Role.values()) {
                            MonsterClass scarer = pairing[0], laugher = pairing[1];
                            Game.Setup setup = side == Role.SCARER
                                    ? new Game.Setup(side, seed, rules, scarer, laugher)
                                    : new Game.Setup(side, seed, rules, laugher, scarer);
                            int focus = focusTeam == null ? 0 : focusTeam == side ? 1 : 2;
                            games.add(new Scheduled(games.size(), pair, names.get(r), contents.get(r), setup, focus));
                        }
                        pair++;
                    }
                }
            }
        }
        return games;
    }

    /** Scarer-laugher class pairs that the roster can field, in a fixed order. */
    static List<MonsterClass[]> pairings(Content content) {
        List<MonsterClass[]> result = new ArrayList<>();
        for (MonsterClass scarer : MonsterClass.values())
            for (MonsterClass laugher : MonsterClass.values())
                if (has(content, scarer, Role.SCARER) && has(content, laugher, Role.LAUGHER))
                    result.add(new MonsterClass[]{scarer, laugher});
        return result;
    }

    private static boolean has(Content content, MonsterClass type, Role team) {
        for (Monster m : content.roster()) if (m.type() == type && m.getRole() == team) return true;
        return false;
    }

    /** Runs all matches, in parallel when available; the result order and values never depend on threads. */
    public List<MatchRecord> run(Content base) {
        List<Scheduled> games = schedule(base);
        return IntStream.range(0, games.size()).parallel().mapToObj(i -> {
            Scheduled s = games.get(i);
            Strategy first = s.focusSeat() == 2 ? versus : strategy;
            Strategy second = s.focusSeat() == 1 ? versus : strategy;
            MatchRecord m = new MatchRunner(s.content(), maxTurns)
                    .run(s.id(), s.pair(), design.name() + "/" + s.rosterName(), s.setup(), first, second);
            return m.withFocus(s.focusSeat());
        }).toList();
    }
}
