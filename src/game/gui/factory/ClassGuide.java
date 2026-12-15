package game.gui.factory;

import game.engine.Rules;
import game.engine.monsters.MonsterClass;

/** Class descriptions shared by the picker and the live player panels. */
public record ClassGuide(String passive, String power, String effect, String tip) {
    private static String moves(game.engine.Moves values, Rules rules) {
        return values.cells().stream().map(n -> String.valueOf(n + rules.extraSteps()))
                .collect(java.util.stream.Collectors.joining("/"));
    }

    public static ClassGuide of(MonsterClass type, Rules rules) {
        return switch (type) {
            case DASHER -> new ClassGuide("Rolls 1–6 move " + moves(rules.dasherMoves(), rules) + " cells.",
                    "Momentum Rush", "Move " + moves(rules.dasherBoostMoves(), rules) + " for " + rules.dasherBoostDuration() + " moves.",
                    "Fast but no door bonus. Brake for energy before you sprint.");
            case DYNAMO -> new ClassGuide("Collect " + rules.dynamoGainPercent() + "% from matching doors.",
                    "Freeze", "Your rival skips their next turn.",
                    "Big rewards need fresh doors. Save a freeze for a close finish.");
            case MULTITASKER -> new ClassGuide("+" + rules.multitaskerGainBonus() + " per matching door. Moves " + moves(rules.multitaskerMoves(), rules) + ".",
                    "Focus", "Full die" + (rules.extraSteps() > 0 ? " + " + rules.extraSteps() : "") + " for " + rules.multitaskerBoostDuration() + " moves.",
                    "Slow but efficient. Build a reserve, then speed through empty stretches.");
            case SCHEMER -> new ClassGuide("+" + rules.schemerGainBonus() + " per matching door.",
                    "Chain Steal", "Take up to " + rules.schemerSteal() + " from your rival and "
                    + rules.schemerStationSteal() + " per station.",
                    "Steal to delay a rich rival. A shield can block the theft.");
        };
    }
}
