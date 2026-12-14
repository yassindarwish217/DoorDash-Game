package game.engine.cards;

import game.engine.Effects;

public final class SwapperCard extends Card {

    public SwapperCard(String name, String description, int rarity) {
        super(name, description, rarity, true);
    }

    @Override
    public void performAction(Effects effects) {
        effects.swapIfBehind();
    }
}
