package game.engine.cards;

import game.engine.Effects;

public final class ShieldCard extends Card {

    public ShieldCard(String name, String description, int rarity) {
        super(name, description, rarity, true); // LUCKY - protects you!
    }

    @Override
    public void performAction(Effects effects) {
        effects.shield();
    }
}
