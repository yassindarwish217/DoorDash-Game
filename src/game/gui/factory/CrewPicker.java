package game.gui.factory;

import game.engine.Role;
import game.engine.Rules;
import game.engine.monsters.Monster;
import game.engine.monsters.MonsterClass;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.Comparator;
import java.util.List;

/** One-team inspector. An empty selection leaves the choice to the engine's seeded shuffle. */
public final class CrewPicker extends VBox {
    private final List<Monster> roster;
    private Role team;
    private Rules rules = Rules.CLASSIC;

    public void rules(Rules selected) {
        rules = selected;
        inspect((Monster) picks.getSelectedToggle().getUserData());
    }
    private final HBox cards = new HBox(8);
    private final VBox guide = new VBox(4);
    private final ToggleGroup picks = new ToggleGroup();
    private final RadioButton random = Factory.selector("Random", picks, null);

    public CrewPicker(List<Monster> roster) {
        super(8);
        this.roster = roster;
        cards.setAlignment(Pos.CENTER);
        guide.setAlignment(Pos.CENTER);
        guide.setMinHeight(124);
        guide.getStyleClass().add("guide");
        setAlignment(Pos.CENTER);
        getChildren().addAll(cards, guide);
        picks.selectedToggleProperty().addListener((obs, old, selected) -> {
            if (selected != null) inspect((Monster) selected.getUserData());
        });
    }

    public RadioButton randomSelector() {
        return random;
    }

    public MonsterClass choice() {
        Monster selected = (Monster) picks.getSelectedToggle().getUserData();
        return selected == null ? null : selected.type();
    }

    public void showTeam(Role team, MonsterClass chosen) {
        this.team = team;
        picks.selectToggle(random);
        if (chosen == null) inspect(null);
        cards.getChildren().clear();
        picks.getToggles().removeIf(t -> t != random);
        roster.stream().filter(m -> m.getRole() == team).sorted(Comparator.comparing(Monster::type))
                .forEach(m -> {
                    RadioButton button = card(m);
                    cards.getChildren().add(button);
                    if (m.type() == chosen) button.setSelected(true);
                });
    }

    private RadioButton card(Monster m) {
        RadioButton pick = Factory.selector("", picks, m);
        pick.getStyleClass().add("crew-card");
        pick.setId(m.getRole() + "-" + m.type());
        pick.setAccessibleText(m.getName() + ", " + m.type().displayName() + ", " + m.getEnergy() + " energy");
        pick.setTooltip(Factory.hint(m.getDescription() + "  ·  " + m.getEnergy() + " starting energy"));
        Label title = Factory.label(m.getName(), "name");
        Label type = Factory.label(m.type().displayName(), "secondary");
        VBox face = new VBox(2, Factory.portrait(m, 84), title, type);
        face.setAlignment(Pos.CENTER);
        pick.setGraphic(face);
        pick.setOnAction(e -> Factory.celebrate(face.getChildren().get(0)));
        pick.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        return pick;
    }

    private void inspect(Monster m) {

        if (m == null) {
            boolean scarer = team == Role.SCARER;
            guide.getChildren().setAll(
                    Factory.status(scarer ? "Fanged doors reward Scarers" : "Smiling doors reward Laughers",
                            scarer ? Symbol.SCARER : Symbol.LAUGHER),
                    Factory.wrapped("Select a portrait for powers and tactics. Random draws a new monster each match.", "secondary"));
            return;
        }
        ClassGuide text = ClassGuide.of(m.type(), rules);
        Label start = Factory.status(m.getEnergy() + " energy   ·   " + text.passive(), Symbol.ENERGY);
        Label power = Factory.status(text.power() + " (" + rules.powerupCost() + ")   ·   " + text.effect(),
                Symbol.ability(m.type()));
        start.setWrapText(true);
        power.setWrapText(true);
        guide.getChildren().setAll(start, power, Factory.wrapped(text.tip(), "secondary"));
    }
}
