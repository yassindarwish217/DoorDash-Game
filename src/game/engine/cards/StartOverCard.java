package game.engine.cards;

import game.engine.Effects;

public final class StartOverCard extends Card {

    public StartOverCard(String name, String description, int rarity, boolean lucky) {
        super(name, description, rarity, lucky);
    }

    @Override
    public void performAction(Effects effects) {
        effects.reset(isLucky());
    }
}
