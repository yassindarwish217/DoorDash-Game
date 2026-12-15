package game.gui.factory;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

/** The bar stops at the target, the numeric reading always shows the full balance. */
public final class EnergyMeter extends VBox {
    private final ProgressBar bar = new ProgressBar();
    private final Label amount = Factory.status("", Symbol.ENERGY);
    private final int target;

    public EnergyMeter(int target) {
        super(4);
        this.target = target;
        bar.setMaxWidth(Double.MAX_VALUE);
        bar.setPrefHeight(14);
        setAlignment(Pos.CENTER);
        getChildren().addAll(amount, bar);
    }

    public void update(int energy) {
        amount.setText(energy + " / " + target);
        bar.setProgress(Math.min(1, (double) energy / target));
        bar.setAccessibleText(energy + " energy of " + target + " required");
    }
}
