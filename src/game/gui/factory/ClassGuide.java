package game.gui.factory;

import game.engine.Rules;
import game.engine.monsters.MonsterClass;

/** Class descriptions shared by the picker and the live player panels. */
public record ClassGuide(String passive, String power, String effect, String tip) {
    public static ClassGuide of(MonsterClass type, Rules rules) {
        return switch (type) {
            case DASHER -> new ClassGuide("Rolls 1–6 move " + rules.dasherMoves() + " cells.",
                    "Momentum Rush", "Move " + rules.dasherBoostMoves() + " for " + rules.dasherBoostDuration() + " moves.",
                    "Fast but no door bonus. Brake for energy before you sprint.");
            case DYNAMO -> new ClassGuide("Collect " + rules.dynamoGainPercent() + "% from matching doors.",
                    "Freeze", "Your rival skips their next turn.",
                    "Big rewards need fresh doors. Save a freeze for a close finish.");
            case MULTITASKER -> new ClassGuide("+" + rules.multitaskerGainBonus() + " per matching door. Moves " + rules.multitaskerMoves() + ".",
                    "Focus", "Move the full die value for " + rules.multitaskerBoostDuration() + " moves.",
                    "Slow but efficient. Build a reserve, then speed through empty stretches.");
            case SCHEMER -> new ClassGuide("+" + rules.schemerGainBonus() + " per matching door.",
                    "Chain Steal", "Take up to " + rules.schemerSteal() + " from your rival and "
                    + rules.schemerStationSteal() + " per station.",
                    "Steal to delay a rich rival. A shield can block the theft.");
        };
    }
}
