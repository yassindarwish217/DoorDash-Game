package game.sim;

import java.util.*;

/** Human-readable rendering of a {@link Report}. Every number comes from summary.json. */
final class Markdown {
    private Markdown() {}

    static String render(Report report) {
        Map<String, Object> s = report.summary();
        Map<String, Object> config = BalanceSimulator.cast(s.get("config"));
        StringBuilder out = new StringBuilder("# Balance run · ").append(config.get("label")).append("\n\n");
        String who = "none".equals(config.get("versus")) ? "strategy " + config.get("strategy") + " on both seats"
                : config.get("strategy") + " against " + config.get("versus") + " on both teams and seats";
        out.append(String.format(Locale.ROOT, "%s design, %s roster, %s blocks (seeds %s–%s), %s, cap %s individual turns.%n%n",
                config.get("design"), config.get("roster"), config.get("blocks"), config.get("seedFirst"),
                config.get("seedLast"), who, config.get("turnCap")));
        out.append("Rules: `").append(config.get("rules")).append("`\n\n");
        for (Object d : (List<?>) s.get("definitions")) out.append("- ").append(d).append('\n');

        if (s.containsKey("strategies")) {
            Map<String, Object> versus = BalanceSimulator.cast(s.get("strategies"));
            section(out, "Head to head (" + versus.get("focus") + " seat's results)", versus.get("rows"));
            out.append('\n');
            table(out, "Seat swaps", Map.of("pairs", versus.get("seatSwapPairs")));
        }

        Map<String, Object> completion = BalanceSimulator.cast(s.get("completion"));
        out.append("\n## Completion\n\n").append(BalanceSimulator.header()).append('\n')
                .append(BalanceSimulator.line(String.valueOf(config.get("label")), report)).append("\n\n");
        table(out, "Finished within", BalanceSimulator.cast(completion.get("finishedWithinTurns")));
        out.append('\n');
        table(out, "Length", Map.of("turns", completion.get("lengthTurns")));
        section(out, "Classes (mirror matches excluded)", s.get("classes"));
        section(out, "Monsters (team as played, mirrors included)", s.get("monsters"));
        section(out, "Teams", s.get("teams"));
        Map<String, Object> seats = new LinkedHashMap<>(BalanceSimulator.cast(s.get("seats")));
        Object paired = seats.remove("pairedSeatSwaps");
        section(out, "First-player advantage", Map.of("seats", seats));
        out.append('\n');
        table(out, "Seat swaps", Map.of("pairs", paired));
        section(out, "Matchups", s.get("matchups"));
        section(out, "Energy progression (matches still running at each turn)", s.get("energyProgression"));
        section(out, "Economy per appearance", s.get("economyPerAppearance"));
        section(out, "Comebacks", s.get("comebacks"));
        section(out, "Cards (swing on resolution, including trades)", s.get("cards"));
        Map<String, Object> abnormal = BalanceSimulator.cast(s.get("abnormal"));
        out.append("\n## Abnormal outcomes\n\n");
        abnormal.forEach((k, v) -> out.append("- ").append(k).append(": ").append(format(v)).append('\n'));
        return out.toString();
    }

    private static void section(StringBuilder out, String title, Object rows) {
        out.append("\n## ").append(title).append("\n\n");
        table(out, "", BalanceSimulator.cast(rows));
    }

    /** Rows are map entries whose values are maps with the same keys. */
    private static void table(StringBuilder out, String corner, Map<String, Object> rows) {
        if (rows.isEmpty()) return;
        List<String> columns = new ArrayList<>(BalanceSimulator.cast(rows.values().iterator().next()).keySet());
        out.append("| ").append(corner).append(" |");
        columns.forEach(c -> out.append(' ').append(c).append(" |"));
        out.append("\n|---|");
        columns.forEach(c -> out.append("---:|"));
        out.append('\n');
        rows.forEach((name, value) -> {
            Map<String, Object> row = BalanceSimulator.cast(value);
            out.append("| ").append(name).append(" |");
            columns.forEach(c -> out.append(' ').append(format(row.get(c))).append(" |"));
            out.append('\n');
        });
    }

    private static String format(Object value) {
        if (value instanceof Double) {
            double d = (Double) value;
            return Double.isNaN(d) ? "–" : Math.abs(d) < 1.5 && d != Math.rint(d)
                    ? String.format(Locale.ROOT, "%.3f", d) : String.format(Locale.ROOT, "%.1f", d);
        }
        return value == null ? "–" : String.valueOf(value);
    }
}
