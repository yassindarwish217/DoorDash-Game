package game.engine.cards;

import game.engine.Effects;

public final class EnergyStealCard extends Card {
    private final int energy;

    public EnergyStealCard(String name, String description, int rarity, int energy) {
        super(name, description, rarity, true);
        this.energy = energy;
    }

    public int getEnergy() {
        return energy;
    }

    @Override
    public void performAction(Effects effects) {
        effects.steal(energy);
    }
}
