package game.gui.view;

import game.ai.Difficulty;
import game.engine.Role;
import game.engine.Rules;
import game.engine.dataloader.DataLoader;
import game.gui.controller.GameController;
import game.gui.controller.MatchOptions;
import game.gui.factory.CrewPicker;
import game.gui.factory.Symbol;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

import static game.gui.factory.Factory.*;

public final class SetupView {
    private Role team;
    private final Label first = label("", "name");
    private final Label second = label("", "name");
    private CrewPicker hero;
    private CrewPicker rival;

    public SetupView(Stage stage, MatchOptions options) {
        Button back = button("Home", "small", () -> new StartView(stage));
        back.setCancelButton(true);
        try {
            var roster = DataLoader.readMonsters();
            hero = new CrewPicker(roster);
            rival = new CrewPicker(roster);
        } catch (IOException error) {
            show(stage, new StackPane(plate(540, wrapped(error.getMessage(), "name"), back)), true);
            return;
        }
        team = options.team();
        ToggleGroup modes = new ToggleGroup();
        var cpu = selector("Against computer", modes, true);
        var local = selector("Local two-player", modes, false);
        var level = new ChoiceBox<Difficulty>();
        level.getItems().setAll(Difficulty.values());
        level.setAccessibleText("Computer difficulty");
        var difficulty = row(8, label("Difficulty", "name"), level);
        difficulty.visibleProperty().bind(cpu.selectedProperty());
        difficulty.managedProperty().bind(difficulty.visibleProperty());
        level.disableProperty().bind(cpu.selectedProperty().not());
        level.valueProperty().addListener((obs, old, value) -> level.setTooltip(hint(value.description())));
        level.setValue(options.difficulty() == null ? Difficulty.MEDIUM : options.difficulty());
        ToggleGroup opening = new ToggleGroup();
        var left = selector("Player 1", opening, false);
        var right = selector("Player 2", opening, true);
        (options.rivalOpens() ? right : left).setSelected(true);
        modes.selectedToggleProperty().addListener((obs, old, next) -> {
            if (next == null) return;
            left.setText(cpu.isSelected() ? "You" : "Player 1");
            right.setText(cpu.isSelected() ? "Computer" : "Player 2");
            updateLabels(cpu.isSelected());
        });
        (options.difficulty() == null ? local : cpu).setSelected(true);
        hero.showTeam(team, options.hero());
        rival.showTeam(team.opposite(), options.rival());
        var swap = button("Swap teams", "small", () -> {
            team = team.opposite();
            hero.showTeam(team, hero.choice());
            rival.showTeam(team.opposite(), rival.choice());
            updateLabels(cpu.isSelected());
        });
        Button start = button("Start match", "primary", () -> GameController.start(stage,
                new MatchOptions(team, hero.choice(), rival.choice(), cpu.isSelected() ? level.getValue() : null,
                        right.isSelected())));
        start.setDefaultButton(true);
        HBox seats = row(16, seat(first, hero), seat(second, rival));
        HBox settings = row(16, cpu, local, difficulty, swap);
        var toolbar = row(16, back, label("Classic", "hero"),
                label("Cell 99   ·   " + Rules.CLASSIC.winningEnergy() + " energy to win", "detail"), fullscreen(stage));
        var bottom = row(12, label("First turn", "name"), left, right, start);
        VBox menu = new VBox(14, toolbar, settings, seats, bottom);
        menu.setAlignment(Pos.CENTER);
        menu.getStyleClass().add("setup");
        show(stage, menu, true);
        start.requestFocus();
    }

    private VBox seat(Label title, CrewPicker picker) {
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        VBox side = plate(530, row(8, title, gap, picker.randomSelector()), picker);
        side.setPrefWidth(530);
        side.getStyleClass().add("seat");
        return side;
    }

    private void updateLabels(boolean computer) {
        teamLabel(first, computer ? "You" : "Player 1", team);
        teamLabel(second, computer ? "Computer" : "Player 2", team.opposite());
    }

    private void teamLabel(Label label, String seat, Role role) {
        label.setText(seat + "  ·  " + (role == Role.SCARER ? "Scarers" : "Laughers"));
        label.setGraphic((role == Role.SCARER ? Symbol.SCARER : Symbol.LAUGHER).draw(26));
    }
}
