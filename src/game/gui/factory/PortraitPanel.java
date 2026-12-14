package game.gui.factory;

import game.engine.Constants;
import game.engine.Player;
import game.engine.Rules;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.VBox;

/** Reusable live player summary, bound to one seat for the lifetime of the match. */
public final class PortraitPanel extends VBox {
    private final Player player;
    private final EnergyMeter meter;
    private final Label turn = Factory.label("", "turn");
    private final Label position = Factory.label("", "detail");
    private final Label progress = Factory.label("", "secondary");
    private final VBox effects = new VBox(4);
    private final ClassGuide guide;

    public PortraitPanel(Player player, Rules rules, String seat, boolean compact) {
        super(compact ? 6 : 10);
        this.player = player;
        meter = new EnergyMeter(rules.winningEnergy());
        var monster = player.getMonster();
        guide = ClassGuide.of(monster.type(), rules);
        setAlignment(Pos.TOP_CENTER);
        setMinWidth(208);
        setMaxWidth(208);
        setMaxHeight(USE_PREF_SIZE);
        getStyleClass().add("plate");
        Label name = Factory.label(player.getName(), "hero");
        Label identity = Factory.label(monster.type().displayName() + "  ·  " + player.getOriginalRole(), "secondary");
        Label power = Factory.status(guide.power(), Symbol.ability(monster.type()));
        Label description = Factory.label(guide.effect(), "secondary");
        description.setWrapText(true);
        progress.setWrapText(true);
        effects.setAlignment(Pos.CENTER);
        getChildren().addAll(Factory.label(seat, "eyebrow"), Factory.portrait(monster, compact ? 88 : 112),
                name, identity, turn, position, meter, progress, power, description,
                Factory.label("Powerup cost  ·  " + rules.powerupCost(), "detail"), effects);
        Tooltip.install(this, Factory.hint(guide.passive() + "\n" + guide.tip()));
    }

    public void update(boolean active) {
        turn.setGraphic(active ? Symbol.RUSH.draw(16) : null);
        turn.setText(active ? "PLAYING" : "WAITING");
        position.setText("Cell " + player.getPosition() + " / " + Constants.WINNING_POSITION);
        meter.update(player.getEnergy());
        progress.setText(player.hasWon() ? "Winner!" : player.energyNeeded() == 0 ? "Ready for the finish"
                : player.energyNeeded() + " energy to go");
        effects.getChildren().clear();
        if (player.isShielded()) effects.getChildren().add(Factory.status("Shield active", Symbol.SHIELD));
        if (player.isFrozen()) effects.getChildren().add(Factory.status("Skip next turn", Symbol.FROST));
        if (player.isConfused()) effects.getChildren().add(Factory.status(
                player.getRole() + " · " + player.getConfusionTurns()
                        + (player.getConfusionTurns() == 1 ? " turn" : " turns"), Symbol.SCRAMBLE));
        if (player.getSpeedTurns() > 0) effects.getChildren().add(Factory.status(
                guide.power() + " · " + player.getSpeedTurns(), Symbol.ability(player.getMonster().type())));
    }
}
