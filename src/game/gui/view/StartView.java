package game.gui.view;

import game.ai.Difficulty;
import game.engine.Role;
import game.engine.Rules;
import game.gui.controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class StartView {

    private final Stage stage;
    private ToggleGroup roleGroup;
    private RadioButton computerMode;
    private ChoiceBox<Difficulty> difficulty;

    public StartView(Stage stage) {
        this.stage = stage;
        buildUI();
    }

    private void buildUI() {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(35));
        root.setStyle("-fx-background-color: #1a1a2e;");

        Text title = new Text("DoorDasH");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 52));
        title.setStyle("-fx-fill: #e94560;");

        Text subtitle = new Text("Scare vs Laugh Touchdown");
        subtitle.setFont(Font.font("Arial", FontWeight.NORMAL, 20));
        subtitle.setStyle("-fx-fill: #a8dadc;");

        Label chooseLabel = new Label("Choose Your Side:");
        chooseLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 16px; -fx-font-weight: bold;");

        roleGroup = new ToggleGroup();

        RadioButton scarerBtn = new RadioButton("  SCARER  -  Scare the children!");
        scarerBtn.setToggleGroup(roleGroup);
        scarerBtn.setUserData(Role.SCARER);
        scarerBtn.setSelected(true);
        scarerBtn.setStyle("-fx-text-fill: #bb86fc; -fx-font-size: 14px;");

        RadioButton laugherBtn = new RadioButton("  LAUGHER  -  Make them laugh!");
        laugherBtn.setToggleGroup(roleGroup);
        laugherBtn.setUserData(Role.LAUGHER);
        laugherBtn.setStyle("-fx-text-fill: #ffb347; -fx-font-size: 14px;");

        VBox roleBox = new VBox(12, scarerBtn, laugherBtn);
        roleBox.setAlignment(Pos.CENTER_LEFT);
        roleBox.setPadding(new Insets(14, 24, 14, 24));
        roleBox.setStyle("-fx-background-color: #16213e; -fx-background-radius: 8; -fx-border-color: #444; -fx-border-radius: 8;");
        roleBox.setMaxWidth(340);

        ToggleGroup modes = new ToggleGroup();
        computerMode = new RadioButton("Against computer");
        RadioButton localMode = new RadioButton("Local two-player");
        for (RadioButton mode : new RadioButton[] {computerMode, localMode}) {
            mode.setToggleGroup(modes);
            mode.setStyle("-fx-text-fill: #e1e9f7; -fx-font-size: 14px;");
        }
        computerMode.setSelected(true);
        // Minimal selector for testing each level; the full setup screen belongs to the interface redesign.
        difficulty = new ChoiceBox<>();
        difficulty.getItems().addAll(Difficulty.values());
        difficulty.setValue(Difficulty.MEDIUM);
        difficulty.setTooltip(new Tooltip());
        difficulty.getTooltip().setText(Difficulty.MEDIUM.description());
        difficulty.valueProperty().addListener((obs, old, level) -> difficulty.getTooltip().setText(level.description()));
        difficulty.disableProperty().bind(computerMode.selectedProperty().not());
        Label difficultyLabel = new Label("Difficulty:");
        difficultyLabel.setStyle("-fx-text-fill: #e1e9f7; -fx-font-size: 14px;");
        HBox modeBox = new HBox(22, computerMode, localMode, difficultyLabel, difficulty);
        modeBox.setAlignment(Pos.CENTER);

        TitledPane instructionsPane = buildInstructionsPane();
        instructionsPane.setMaxWidth(640);

        Button startBtn = new Button("  START GAME  ");
        startBtn.setStyle(btnStyle("#e94560"));
        startBtn.setOnMouseEntered(e -> startBtn.setStyle(btnStyle("#c0392b")));
        startBtn.setOnMouseExited(e -> startBtn.setStyle(btnStyle("#e94560")));
        startBtn.setDefaultButton(true);
        startBtn.setOnAction(e -> startGame());

        root.getChildren().addAll(title, subtitle, chooseLabel, roleBox, modeBox, instructionsPane, startBtn);

        Scene scene = new Scene(root, 700, 740);
        stage.setScene(scene);
    }

    private String btnStyle(String color) {
        return "-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-size: 17px; "
             + "-fx-font-weight: bold; -fx-padding: 12 36; -fx-background-radius: 6; -fx-cursor: hand;";
    }

    private TitledPane buildInstructionsPane() {
        Rules r = Rules.CLASSIC;
        String text =
            "OBJECTIVE: Reach cell 99 with at least " + r.winningEnergy() + " energy to win!\n\n"
          + "YOUR TURN: Optionally buy your power (" + r.powerupCost() + " energy), then roll [R].\n"
          + "  When two cells are possible, choose: MOVE the full distance [M] or BRAKE one\n"
          + "  cell short [B]. Braking lets you pick your own door and dodge the other team's.\n"
          + "  Overshooting stops at 99. Short of energy at 99? You stay and recharge\n"
          + "  +" + r.finishRecharge() + " each turn instead of rolling. Both monsters may wait there.\n\n"
          + "CELL TYPES:\n"
          + "  Normal (Gray)          - No effect\n"
          + "  SCARER Door (Purple)   - Boosts SCARER team, damages LAUGHER team (once per game)\n"
          + "  LAUGHER Door (Orange)  - Boosts LAUGHER team, damages SCARER team (once per game)\n"
          + "  Card Cell (Gold)       - Draw a special card\n"
          + "  Conveyor Belt (Teal)   - Transport forward\n"
          + "  Contamination Sock (Red) - Transport back, lose " + r.slipPenalty() + " energy\n"
          + "  Monster Cell (Green)   - Ally: free power | Enemy: swap if richer\n\n"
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
          + "  Shield           - Block the next energy loss or theft\n"
          + "  Contamination Code - You slide back " + r.resetSetback() + " cells\n"
          + "  2319 Alert       - Opponent slides back " + r.resetSetback() + " cells\n"
          + "  Mind Scramble    - Both roles swapped for 2 turns\n"
          + "  Total Confusion  - Both roles swapped for 3 turns";

        TextArea ta = new TextArea(text);
        ta.setEditable(false);
        ta.setWrapText(false);
        ta.setPrefHeight(210);
        ta.setStyle("-fx-control-inner-background: #0f3460; -fx-text-fill: #cccccc; -fx-font-size: 12px; -fx-font-family: monospace;");

        TitledPane pane = new TitledPane("Game Instructions  (click to expand)", ta);
        pane.setExpanded(false);
        pane.setStyle("-fx-text-fill: #a8dadc; -fx-font-size: 13px;");
        return pane;
    }

    private void startGame() {
        Role role = (Role) roleGroup.getSelectedToggle().getUserData();
        GameController.start(stage, role, computerMode.isSelected() ? difficulty.getValue() : null);
    }
}
