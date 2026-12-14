package game.gui.view;

import game.ai.Difficulty;
import game.engine.Role;
import game.engine.Rules;
import game.engine.dataloader.DataLoader;
import game.gui.controller.GameController;
import game.gui.factory.CrewPicker;
import game.gui.factory.Factory;
import game.gui.factory.Symbol;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class StartView {
    private final Stage stage;

    public StartView(Stage stage) {
        this.stage = stage;
        try {
            buildUI();
        } catch (IOException error) {
            Label message = Factory.label("Cannot load monsters.csv\n" + error.getMessage(), "name");
            message.setWrapText(true);
            VBox errorBox = new VBox(16, message, Factory.button("Retry", "primary", () -> new StartView(stage)));
            errorBox.getStyleClass().add("plate");
            errorBox.setAlignment(Pos.CENTER);
            stage.setScene(Factory.scene(errorBox, 640, 360, true));
        }
    }

    private void buildUI() throws IOException {
        CrewPicker crew = new CrewPicker(DataLoader.readMonsters());
        ToggleGroup teams = new ToggleGroup();
        RadioButton scarer = Factory.selector("Scarers", teams, Role.SCARER);
        RadioButton laugher = Factory.selector("Laughers", teams, Role.LAUGHER);
        scarer.setGraphic(Symbol.SCARER.draw(24));
        laugher.setGraphic(Symbol.LAUGHER.draw(24));
        teams.selectedToggleProperty().addListener((obs, old, team) -> {
            if (team != null) crew.showTeam((Role) team.getUserData());
        });
        scarer.setSelected(true);
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        crew.randomSelector().setMinHeight(40);
        HBox teamRow = new HBox(12, scarer, laugher, gap, crew.randomSelector());
        teamRow.setAlignment(Pos.CENTER);

        ToggleGroup modes = new ToggleGroup();
        RadioButton computer = Factory.selector("Against computer", modes, true);
        RadioButton local = Factory.selector("Local two-player", modes, false);
        computer.setSelected(true);
        ChoiceBox<Difficulty> difficulty = new ChoiceBox<>();
        difficulty.getItems().addAll(Difficulty.values());
        difficulty.setValue(Difficulty.MEDIUM);
        difficulty.setAccessibleText("Computer difficulty");
        difficulty.setTooltip(Factory.hint(Difficulty.MEDIUM.description()));
        difficulty.valueProperty().addListener((obs, old, level) -> difficulty.getTooltip().setText(level.description()));
        difficulty.disableProperty().bind(computer.selectedProperty().not());
        HBox modeRow = new HBox(12, computer, difficulty, local);
        modeRow.setAlignment(Pos.CENTER);

        Button play = Factory.button("START GAME", "primary", () ->
                GameController.start(stage, (Role) teams.getSelectedToggle().getUserData(),
                        computer.isSelected() ? difficulty.getValue() : null, crew.choice()));
        play.setDefaultButton(true);
        Button help = Factory.button("How to play", "secondary-action", this::instructions);
        HBox actions = new HBox(16, help, play);
        actions.setAlignment(Pos.CENTER);
        VBox plate = new VBox(12, teamRow, crew, modeRow, actions);
        plate.setAlignment(Pos.CENTER);
        plate.setMaxWidth(620);
        plate.getStyleClass().add("plate");
        VBox root = new VBox(4, Factory.logo(380), plate);
        root.setAlignment(Pos.CENTER);
        stage.setScene(Factory.scene(root, 1160, 660, false));
    }

    private void instructions() {
        Rules r = Rules.CLASSIC;
        String text =
            "OBJECTIVE: Reach cell 99 with at least " + r.winningEnergy() + " energy to win!\n\n"
          + "YOUR TURN: Optionally buy your power (" + r.powerupCost() + " energy), then roll [R].\n"
          + "  When two cells are possible, choose: MOVE the full distance [M] or BRAKE one\n"
          + "  cell short [B]. Braking lets you pick your own door and dodge the other team's.\n"
          + "  Overshooting stops at 99. Short of energy at 99? You stay and recharge\n"
          + "  +" + r.finishRecharge() + " each turn instead of rolling. Both monsters may wait there.\n\n"
          + "CELL TYPES:\n"
          + "  Normal (Blue)          - No effect\n"
          + "  SCARER Door (Fangs)   - Boosts SCARER team, damages LAUGHER team (once per game)\n"
          + "  LAUGHER Door (Smile)  - Boosts LAUGHER team, damages SCARER team (once per game)\n"
          + "  Card Cell (Gold)       - Draw a special card\n"
          + "  Conveyor Belt (Teal)   - Transport forward\n"
          + "  Contamination Sock (Red) - Transport back, lose " + r.slipPenalty() + " energy\n"
          + "  Monster portrait   - Ally: free power | Enemy: lose any energy above theirs\n\n"
          + "MONSTER TYPES:\n"
          + "  Dasher      - Moves " + r.dasherMoves() + " for rolls 1-6. Power: Momentum Rush,\n"
          + "                " + r.dasherBoostMoves() + " for " + r.dasherBoostDuration() + " moves. Fast, but no energy bonus.\n"
          + "  Dynamo      - Doors pay " + r.dynamoGainPercent() + "%. Power: Freeze, the rival skips a turn.\n"
          + "  MultiTasker - Moves " + r.multitaskerMoves() + ", +" + r.multitaskerGainBonus() + " per rewarding door.\n"
          + "                Power: Focus, plain die speed for " + r.multitaskerBoostDuration() + " moves.\n"
          + "  Schemer     - +" + r.schemerGainBonus() + " per rewarding door. Power: Chain Steal, take " + r.schemerSteal() + "\n"
          + "                from the rival and " + r.schemerStationSteal() + " from each stationed monster.\n\n"
          + "CARDS:\n"
          + "  Position Swap    - Swap places with opponent (if you're behind)\n"
          + "  Energy Steal     - Steal energy from opponent\n"
          + "  Shield           - Remove the rival’s shield and block the next loss or theft\n"
          + "  Contamination Code - You slide back " + r.resetSetback() + " cells\n"
          + "  Sludge Alert       - Opponent slides back " + r.resetSetback() + " cells\n"
          + "  Mind Scramble    - Both roles swapped for 2 turns\n"
          + "  Total Confusion  - Both roles swapped for 3 turns";

        TextArea body = new TextArea(text);
        body.setEditable(false);
        body.setWrapText(true);
        VBox.setVgrow(body, Priority.ALWAYS);
        var previous = stage.getScene();
        Button back = Factory.button("Back", "primary", () -> stage.setScene(previous));
        back.setCancelButton(true);
        VBox guide = new VBox(12, Factory.label("How to play", "name"), body, back);
        guide.setMaxSize(720, 580);
        guide.setAlignment(Pos.CENTER);
        guide.getStyleClass().add("plate");
        stage.setScene(Factory.scene(guide, 1160, 660, false));
    }
}
