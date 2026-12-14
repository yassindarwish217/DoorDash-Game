package game.sim;

import game.engine.Content;
import game.engine.Role;
import game.engine.Rules;
import game.engine.monsters.MonsterClass;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Command-line entry point for headless balance experiments. Example:
 * <pre>
 * java -cp target/classes game.sim.BalanceSimulator --rules CLASSIC --design matrix --roster both \
 *      --blocks 300 --seed 1000000 --strategy CPU --turn-cap 1000 --out target/balance/classic
 * </pre>
 * {@code --strategy} and {@code --versus} also accept the
 * computer players EASY, MEDIUM and HARD. {@code --set name=value} overrides one rule (repeatable). {@code --sweep name=a,b,c} runs one
 * experiment per value and prints a comparison line for each. {@code --out} writes summary.json,
 * report.md and, with {@code --matches}, one CSV row per match.
 */
public final class BalanceSimulator {
    private BalanceSimulator() {}

    public static void main(String[] args) throws IOException {
        Map<String, List<String>> options = parse(args);
        Rules rules = Rules.named(single(options, "rules", "CLASSIC"));
        for (String override : options.getOrDefault("set", List.of())) {
            String[] kv = override.split("=", 2);
            if (kv.length != 2) throw new IllegalArgumentException("--set expects name=value");
            rules = rules.with(kv[0], kv[1]);
        }
        Experiment.Design design = Experiment.Design.valueOf(single(options, "design", "matrix").toUpperCase(Locale.ROOT));
        Experiment.Roster roster = Experiment.Roster.valueOf(single(options, "roster", "standard").toUpperCase(Locale.ROOT));
        int blocks = Integer.parseInt(single(options, "blocks", "100"));
        long seed = Long.parseLong(single(options, "seed", "1"));
        Strategy strategy = Strategy.parse(single(options, "strategy", "CPU"));
        Strategy versus = options.containsKey("versus") ? Strategy.parse(single(options, "versus", "")) : null;
        int cap = Integer.parseInt(single(options, "turn-cap", "1000"));
        String label = single(options, "label", rules.name());
        Content content = Content.load();

        List<String> sweep = options.getOrDefault("sweep", List.of());
        if (sweep.size() > 1) throw new IllegalArgumentException("Use at most one --sweep");
        List<Rules> variants = new ArrayList<>();
        if (sweep.isEmpty()) variants.add(rules);
        else {
            String[] kv = sweep.get(0).split("=", 2);
            for (String value : kv[1].split(",")) variants.add(rules.with(kv[0], value).renamed(kv[0] + "=" + value));
        }
        long anomalies = 0;
        System.out.println(header());
        for (Rules variant : variants) {
            Experiment experiment = new Experiment(sweep.isEmpty() ? label : label + " " + variant.name(),
                    variant, design, roster, blocks, seed, strategy, versus, cap);
            long start = System.nanoTime();
            List<MatchRecord> matches = experiment.run(content);
            Report report = new Report(experiment, matches);
            double[] ci = report.focusInterval();
            System.out.println(line(experiment.label(), report)
                    + (versus == null ? "" : String.format(Locale.ROOT, " | %s vs %s: %.1f%% (95%% CI %.1f–%.1f)",
                    strategy.name(), versus.name(), 100 * report.focusDecisiveRate(), 100 * ci[0], 100 * ci[1])));
            System.err.printf(Locale.ROOT, "  (%.1fs)%n", (System.nanoTime() - start) / 1e9);
            anomalies += report.anomalies();
            if (options.containsKey("out")) {
                Path out = Path.of(single(options, "out", ""));
                if (!sweep.isEmpty()) out = out.resolve(variant.name().replaceAll("[^A-Za-z0-9=.-]", "_"));
                write(out, experiment, report, matches, options.containsKey("matches"));
            }
        }
        if (anomalies > 0) {
            System.err.println(anomalies + " anomalous matches; see abnormal outcomes in the report");
            System.exit(2);
        }
    }

    static String header() {
        return "label | matches | <=150 % | finished % | median(all) | p95(fin) | max(fin) | "
                + "Dasher Dynamo MultiT Schemer (decisive) | Scarer % | 1st seat % | anomalies";
    }

    static String line(String label, Report report) {
        Map<String, Object> completion = cast(report.summary().get("completion"));
        Map<String, Object> lengths = cast(completion.get("lengthTurns"));
        StringBuilder classes = new StringBuilder();
        for (MonsterClass type : MonsterClass.values())
            classes.append(String.format(Locale.ROOT, "%5.1f ", 100 * report.classDecisiveRate(type)));
        long finished = (long) completion.get("finished");
        return String.format(Locale.ROOT, "%s | %d | %.2f | %.2f | %s | %s | %s | %s| %.1f | %.1f | %d",
                label, report.size(), 100.0 * report.finishedWithin(150) / report.size(),
                100.0 * finished / report.size(), lengths.get("medianOfAll"), lengths.get("finishedP95"),
                lengths.get("finishedMax"), classes, 100 * report.teamDecisiveRate(Role.SCARER),
                100 * report.firstSeatDecisiveRate(), report.anomalies());
    }

    @SuppressWarnings("unchecked")
    static Map<String, Object> cast(Object value) { return (Map<String, Object>) value; }

    static void write(Path out, Experiment experiment, Report report, List<MatchRecord> matches, boolean rows)
            throws IOException {
        Files.createDirectories(out);
        Files.writeString(out.resolve("summary.json"), Json.write(report.summary()), StandardCharsets.UTF_8);
        Files.writeString(out.resolve("report.md"), Markdown.render(report), StandardCharsets.UTF_8);
        if (rows) Files.writeString(out.resolve("matches.csv"), csv(matches), StandardCharsets.UTF_8);
    }

    static String csv(List<MatchRecord> matches) {
        StringBuilder out = new StringBuilder("id,pair,seed,design,firstTeam,firstClass,firstMonster,secondClass,"
                + "secondMonster,winnerSeat,turns,firstEnergy,secondEnergy,firstPowers,secondPowers,anomaly\n");
        for (MatchRecord m : matches) {
            out.append(m.id()).append(',').append(m.pair()).append(',').append(m.seed()).append(',')
                    .append(m.design()).append(',').append(m.first().team()).append(',')
                    .append(m.first().type()).append(',').append(m.first().monster().replace(',', ' ')).append(',')
                    .append(m.second().type()).append(',').append(m.second().monster().replace(',', ' ')).append(',')
                    .append(m.winnerSeat()).append(',').append(m.turns()).append(',')
                    .append(m.first().endEnergy()).append(',').append(m.second().endEnergy()).append(',')
                    .append(m.first().powers()).append(',').append(m.second().powers()).append(',')
                    .append(m.anomaly().replace(',', ';')).append('\n');
        }
        return out.toString();
    }

    private static Map<String, List<String>> parse(String[] args) {
        Map<String, List<String>> options = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (!args[i].startsWith("--")) throw new IllegalArgumentException("Unexpected argument " + args[i]);
            String key = args[i].substring(2);
            boolean flag = key.equals("matches");
            String value = flag ? "true" : (i + 1 < args.length ? args[++i] : null);
            if (value == null) throw new IllegalArgumentException("Missing value for --" + key);
            options.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
        }
        return options;
    }

    private static String single(Map<String, List<String>> options, String key, String fallback) {
        List<String> values = options.get(key);
        if (values == null) return fallback;
        if (values.size() != 1) throw new IllegalArgumentException("Repeat only --set; --" + key + " was repeated");
        return values.get(0);
    }
}
