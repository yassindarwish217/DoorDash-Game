package game.gui.controller;

import game.engine.*;
import game.gui.view.GameOverView;
import game.gui.view.GameView;
import game.gui.view.StartView;
import javafx.animation.PauseTransition;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.stream.Collectors;

import static game.engine.Game.Action.*;

public final class GameController {
    private final Stage stage;
    private final boolean computerOpponent;
    private final PauseTransition computerDelay = new PauseTransition(Duration.millis(650));
    private final Game game;
    private final GameView view;

    public static void start(Stage stage, Role side, boolean computerOpponent) {
        try {
            new GameController(stage, new Game(side), computerOpponent);
        } catch (IOException ex) {
            showError(stage, "Failed to load game data:\n" + ex.getMessage());
        }
    }

    GameController(Stage stage, Game game, boolean computerOpponent) {
        this.stage = stage;
        this.computerOpponent = computerOpponent;
        this.game = game;
        view = new GameView(this, game);
        view.show(stage);
        view.updateAll("Game started! Good luck!\n--- " + game.getCurrent().getName() + "'s Turn ---");
        refresh();
    }

    public boolean isComputerTurn() {
        return computerOpponent && game.getCurrent() == game.getOpponent();
    }

    /** Enables the human's legal actions, or schedules the computer's next single command. */
    private void refresh() {
        boolean human = !isComputerTurn();
        view.setButtonStates(human && game.can(POWER), human && game.can(ROLL), human && game.can(MOVE));
        if (!human) {
            Game.Command command = game.command(ComputerPolicy.choose(game));
            computerDelay.setOnFinished(event -> {
                if (!stage.isShowing() || stage.getScene() != view.getScene()) return;
                apply(command);
            });
            computerDelay.playFromStart();
        }
    }

    public void handleUsePowerup() { human(POWER); }
    public void handleRollDice() { human(ROLL); }
    public void handleMove() { human(MOVE); }
    public void handleBrake() { human(BRAKE); }

    private void human(Game.Action action) {
        if (!isComputerTurn() && stage.getScene() == view.getScene()) apply(game.command(action));
    }

    private void apply(Game.Command command) {
        Game.Result result = game.submit(command);
        if (!result.accepted()) {
            showError(stage, result.rejection().name().replace('_', ' '));
            return;
        }
        if (result.drawn() != null) view.showCardDrawn(result.drawn());
        else if (command.action() == ROLL) view.clearCardDrawn();
        view.updateAll(result.events().stream().map(GameController::describe).collect(Collectors.joining("\n")));
        if (game.getWinner() != null) {
            new GameOverView(stage, game, game.getWinner(), this);
            return;
        }
        refresh();
    }

    private static String describe(GameEvent e) {
        String name = e.subject();
        return switch (e.kind()) {
            case TURN -> "--- Turn " + e.after() + ": " + name + "'s Turn ---";
            case ROLL -> name + " rolled " + e.after();
            case CHOICE -> name + " may move to " + e.before() + " or brake at " + e.after();
            case REWARD, RECHARGE, PAYMENT, LOSS, TRANSFER ->
                    name + " energy " + e.before() + " → " + e.after() + " (" + e.detail() + ")";
            case MOVE, SWAP, RESET, TRANSPORT ->
                    name + " moved " + e.before() + " → " + e.after() + " (" + e.detail() + ")";
            case CONFUSION, SPEED -> name + " " + e.detail() + " (" + e.after() + ")";
            default -> "[" + e.kind() + "] " + name + " · " + e.detail();
        };
    }

    public void restartGame() {
        computerDelay.stop();
        start(stage, game.getPlayer().getOriginalRole(), computerOpponent);
    }

    public void returnToMenu() {
        computerDelay.stop();
        new StartView(stage);
    }

    private static void showError(Stage stage, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Action Not Allowed");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(stage);
        alert.showAndWait();
    }
}
