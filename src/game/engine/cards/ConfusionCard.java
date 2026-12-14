package game.engine.cards;

import game.engine.Effects;

public final class ConfusionCard extends Card {
    private final int duration;

    public ConfusionCard(String name, String description, int rarity, int duration) {
        super(name, description, rarity, false);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public void performAction(Effects effects) {
        effects.confuse(duration);
    }
}
