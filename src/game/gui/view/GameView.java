package game.gui.view;

import game.engine.*;
import game.engine.cards.Card;
import game.gui.factory.*;
import game.gui.controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.layout.*;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class GameView {

    private final boolean compact;

    private final GameController controller;
    private final Game game;
    private Scene scene;

    // Board cells
    private final BoardTile[] cellNodes = new BoardTile[Constants.BOARD_SIZE];
    private PortraitPanel playerPanel;
    private PortraitPanel opponentPanel;

    // Header
    private Label turnLabel;
    private Label currentTurnLabel;
    private Label diceLabel;

    // Actions
    private Button powerupBtn;
    private Button rollBtn;
    private Button moveBtn;
    private Button brakeBtn;
    private Label frozenWarningLabel;

    // Card area
    private Label cardNameLabel;
    private Label cardEffectLabel;
    private Label deckLabel;

    // Log
    private TextArea logArea;

    public GameView(GameController controller, Game game) {
        this(controller, game, Screen.getPrimary().getVisualBounds().getHeight());
    }

    public GameView(GameController controller, Game game, double availableHeight) {
        compact = availableHeight < 864;
        this.controller = controller;
        this.game = game;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // PUBLIC API
    // ─────────────────────────────────────────────────────────────────────────

    public void show(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(buildHeader());
        root.setCenter(buildCenter());
        root.setBottom(buildBottom());
        scene = Factory.scene(root, 1120, compact ? 660 : 816, true);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.R), rollBtn::fire);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.P), powerupBtn::fire);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.M), moveBtn::fire);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.B), brakeBtn::fire);
        stage.setScene(scene);
        rollBtn.requestFocus();
    }

    public Scene getScene() {
        return scene;
    }

    public void updateAll(String logMessage) {
        for (BoardTile tile : cellNodes) tile.update(game);
        playerPanel.update(game.getCurrent() == game.getPlayer());
        opponentPanel.update(game.getCurrent() == game.getOpponent());
        updateTurnIndicator();
        deckLabel.setText("Deck: " + game.getBoard().cardsRemaining() + " cards");
        appendLog(logMessage);
    }

    public void setButtonStates(boolean powerupEnabled, boolean rollEnabled, boolean choiceEnabled) {
        boolean actionFocused = rollBtn.isFocused() || powerupBtn.isFocused()
                || moveBtn.isFocused() || brakeBtn.isFocused();
        powerupBtn.setDisable(!powerupEnabled);
        rollBtn.setDisable(!rollEnabled);
        moveBtn.setDisable(!choiceEnabled);
        brakeBtn.setDisable(!choiceEnabled);
        if (actionFocused) {
            if (choiceEnabled) moveBtn.requestFocus();
            else if (rollEnabled) rollBtn.requestFocus();
        }
        Game.Choice choice = game.getChoice();
        rollBtn.setText(game.recharging(game.getCurrent()) && !game.getCurrent().isFrozen()
                ? "Recharge +" + game.getRules().finishRecharge() + " [R]" : "Roll dice [R]");
        moveBtn.setText(choice == null ? "Move [M]" : "Move to " + choice.moveDestination() + " [M]");
        brakeBtn.setText(choice == null ? "Brake [B]" : "Brake at " + choice.brakeDestination() + " [B]");
        updateFrozenWarning();
    }

    public void updateTurnIndicator() {
        Player cur = game.getCurrent();
        turnLabel.setText("Turn: " + game.getTurnNumber());
        currentTurnLabel.setText(cur.getName() + "'s Turn"
                + (cur.getRole() != cur.getOriginalRole() ? "  [CONFUSED]" : ""));
        int roll = game.getLastDiceRoll();
        diceLabel.setText("Dice: " + (roll == 0 ? "-" : String.valueOf(roll)));
        diceLabel.setGraphic(roll == 0 ? null : Symbol.die(roll, 26));
    }

    public void showCardDrawn(Card card) {
        cardNameLabel.setText("Last Card: " + card.getName());
        cardEffectLabel.setText("  " + card.getDescription());
    }

    public void clearCardDrawn() {
        cardNameLabel.setText("Last Card: none");
        cardEffectLabel.setText("");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // BUILD — HEADER
    // ─────────────────────────────────────────────────────────────────────────

    private HBox buildHeader() {
        turnLabel = Factory.label("", "detail");
        currentTurnLabel = Factory.label("", "name");
        diceLabel = Factory.label("", "turn");
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        HBox bar = new HBox(24, Factory.logo(126), gap, turnLabel, currentTurnLabel, diceLabel);
        bar.setPadding(new Insets(0, 20, 0, 20));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.getStyleClass().add("bar");
        return bar;
    }

    private HBox buildCenter() {
        playerPanel = new PortraitPanel(game.getPlayer(), game.getRules(),
                controller.getDifficulty() == null ? "PLAYER 1" : "YOU", compact);
        opponentPanel = new PortraitPanel(game.getOpponent(), game.getRules(),
                controller.getDifficulty() == null ? "PLAYER 2" : "COMPUTER", compact);

        VBox mid = new VBox(compact ? 4 : 6);
        mid.setPrefWidth(560);
        mid.setMaxWidth(560);
        mid.setAlignment(Pos.TOP_CENTER);
        mid.getChildren().addAll(buildBoardPane(), buildActionPanel(), buildCardPanel());

        HBox center = new HBox(20, playerPanel, mid, opponentPanel);
        center.setPadding(new Insets(8, 10, 4, 10));
        center.setAlignment(Pos.TOP_CENTER);
        return center;
    }

    private GridPane buildBoardPane() {
        GridPane grid = new GridPane();
        grid.setHgap(1);
        grid.setVgap(1);
        grid.setMaxWidth(Region.USE_PREF_SIZE);
        grid.getStyleClass().add("board");
        for (int i = 0; i < cellNodes.length; i++) {
            Board.Coordinate point = Board.coordinate(i);
            cellNodes[i] = new BoardTile(game, i, compact ? 42 : 52);
            grid.add(cellNodes[i], point.column(), Constants.BOARD_ROWS - 1 - point.row());
        }
        return grid;
    }

    private VBox buildActionPanel() {
        frozenWarningLabel = Factory.label("", "detail");
        powerupBtn = Factory.button("Powerup · " + game.getRules().powerupCost() + " [P]", "power", controller::handleUsePowerup);
        rollBtn = Factory.button("Roll dice [R]", "primary", controller::handleRollDice);
        moveBtn = Factory.button("Move [M]", "move", controller::handleMove);
        brakeBtn = Factory.button("Brake [B]", "brake", controller::handleBrake);

        HBox btnRow = new HBox(10, powerupBtn, rollBtn, moveBtn, brakeBtn);
        btnRow.getStyleClass().add("actions");
        btnRow.setAlignment(Pos.CENTER);

        VBox panel = new VBox(4, frozenWarningLabel, btnRow);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(4, 0, 2, 0));
        return panel;
    }

    private HBox buildCardPanel() {
        cardNameLabel = Factory.label("Last Card: none", "turn");
        cardNameLabel.setGraphic(Symbol.CARD.draw(18));
        cardEffectLabel = Factory.label("", "secondary");
        cardEffectLabel.setWrapText(true);
        deckLabel = Factory.label("Deck: " + game.getBoard().cardsRemaining() + " cards", "secondary");
        deckLabel.setMinWidth(Region.USE_PREF_SIZE);
        cardNameLabel.setMinWidth(Region.USE_PREF_SIZE);

        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);

        HBox panel = new HBox(10, cardNameLabel, cardEffectLabel, gap, deckLabel);
        panel.setAlignment(Pos.CENTER_LEFT);
        panel.setPadding(new Insets(5, 10, 5, 10));
        panel.getStyleClass().add("bar");
        return panel;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // BUILD — BOTTOM (log)
    // ─────────────────────────────────────────────────────────────────────────

    private VBox buildBottom() {
        logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setAccessibleText("Game log");
        logArea.setPrefHeight(compact ? 48 : 92);
        logArea.setMinHeight(40);
        VBox bottom = new VBox(logArea);
        bottom.setPadding(new Insets(2, 10, 8, 10));
        return bottom;
    }

    private void appendLog(String msg) {
        if (msg == null || msg.isEmpty()) return;
        logArea.appendText(msg + "\n");
        logArea.setScrollTop(Double.MAX_VALUE);
    }

    private void updateFrozenWarning() {
        Player cur = game.getCurrent();
        if (controller.isComputerTurn()) {
            String who = "Computer (" + controller.getDifficulty().displayName() + ")";
            frozenWarningLabel.setText(cur.isFrozen() ? who + " is frozen and will skip its turn…" : who + " is thinking…");
        } else {
            frozenWarningLabel.setText(cur.isFrozen() ? cur.getName() + " is frozen. Roll to skip the turn."
                    : game.getChoice() != null ? "Choose: move the full distance or brake one cell short."
                    : game.recharging(cur) ? cur.getName() + " is charging at the finish." : "");
        }
    }

}
