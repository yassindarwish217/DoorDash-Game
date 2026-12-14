package game.gui.controller;

import game.ai.Budget;
import game.ai.ComputerPlayer;
import game.ai.Decision;
import game.ai.Difficulty;
import game.engine.*;
import game.engine.monsters.MonsterClass;
import game.gui.view.GameOverView;
import game.gui.view.GameView;
import game.gui.view.StartView;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import static game.engine.Game.Action.*;

/**
 * Connects one match to its window. The computer thinks on a background thread: the decision is
 * prepared from the live game on the JavaFX thread, computed on a private planning copy, and applied
 * back on the JavaFX thread only if this controller, its scene and the same turn are still current.
 * A restart, rematch or return to the menu cancels it, so a stale answer can never reach a new match.
 */
public final class GameController {
    /** One daemon worker for all computer decisions; a new decision only starts after the last is applied or cancelled. */
    private static final ExecutorService THINKER = Executors.newSingleThreadExecutor(task -> {
        Thread thread = new Thread(task, "computer-player");
        thread.setDaemon(true);
        return thread;
    });
    /** Minimum time a computer step stays visible, so each roll and choice can be followed. */
    static final Duration STEP = Duration.millis(650);

    private final Stage stage;
    private final Difficulty difficulty;
    private final ComputerPlayer computer;
    private final PauseTransition computerDelay = new PauseTransition();
    private final Game game;
    private final MonsterClass selectedClass;
    private final GameView view;
    private Decision thinking;
    private boolean closed;

    /** A null difficulty means local two-player. */
    public static void start(Stage stage, Role side, Difficulty difficulty) {
        start(stage, side, difficulty, null);
    }

    public static void start(Stage stage, Role side, Difficulty difficulty, MonsterClass selectedClass) {
        try {
            var setup = new Game.Setup(side, ThreadLocalRandom.current().nextLong(), Rules.CLASSIC, selectedClass, null);
            new GameController(stage, new Game(Content.load(), setup), difficulty,
                    ThreadLocalRandom.current().nextLong(), selectedClass);
        } catch (IOException | IllegalArgumentException ex) {
            showError(stage, "Failed to load game data:\n" + ex.getMessage());
        }
    }

    GameController(Stage stage, Game game, Difficulty difficulty) {
        this(stage, game, difficulty, ThreadLocalRandom.current().nextLong());
    }

    /** The computer's decision seed is independent of the match seed. */
    GameController(Stage stage, Game game, Difficulty difficulty, long computerSeed) {
        this(stage, game, difficulty, computerSeed, null);
    }

    private GameController(Stage stage, Game game, Difficulty difficulty, long computerSeed, MonsterClass selectedClass) {
        this.selectedClass = selectedClass;
        this.stage = stage;
        this.difficulty = difficulty;
        this.computer = difficulty == null ? null : ComputerPlayer.create(difficulty, computerSeed, Budget.INTERACTIVE);
        this.game = game;
        view = new GameView(this, game);
        view.show(stage);
        view.updateAll("Game started! Good luck!\n--- " + game.getCurrent().getName() + "'s Turn ---");
        refresh();
    }

    public boolean isComputerTurn() {
        return computer != null && game.getCurrent() == game.getOpponent() && game.getWinner() == null;
    }

    /** The opponent's difficulty, or null in local two-player. */
    public Difficulty getDifficulty() { return difficulty; }

    /** True while this controller's match is the one on screen. */
    private boolean current() { return !closed && stage.isShowing() && stage.getScene() == view.getScene(); }

    /** Enables the human's legal actions, or starts the computer's next single command. */
    private void refresh() {
        boolean human = !isComputerTurn();
        view.setButtonStates(human && game.can(POWER), human && game.can(ROLL), human && game.can(MOVE));
        if (!human) think();
    }

    private void think() {
        Decision decision = computer.prepare(game);   // copies the visible state on the JavaFX thread
        Game.Command template = game.command(ROLL);
        thinking = decision;
        long started = System.nanoTime();
        CompletableFuture.supplyAsync(decision::decide, THINKER)
                .exceptionally(failure -> null)
                .thenAccept(action -> Platform.runLater(() -> {
                    if (thinking != decision || decision.isCancelled() || !current()) return;
                    Game.Command command = new Game.Command(template.actor(), template.turn(),
                            action == null ? Decision.fallback(game) : action);
                    Duration left = STEP.subtract(Duration.millis((System.nanoTime() - started) / 1e6));
                    computerDelay.setDuration(left.greaterThan(Duration.ZERO) ? left : Duration.ONE);
                    computerDelay.setOnFinished(event -> {
                        if (thinking != decision || !current()) return;
                        thinking = null;
                        apply(command);
                    });
                    computerDelay.playFromStart();
                }));
    }

    /** Stops any pending computer work for this match; its answer will be discarded. */
    private void close() {
        closed = true;
        computerDelay.stop();
        if (thinking != null) thinking.cancel();
        thinking = null;
    }

    public void handleUsePowerup() { human(POWER); }
    public void handleRollDice() { human(ROLL); }
    public void handleMove() { human(MOVE); }
    public void handleBrake() { human(BRAKE); }

    private void human(Game.Action action) {
        if (!isComputerTurn() && current()) apply(game.command(action));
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
            computerDelay.stop();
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
        close();
        start(stage, game.getPlayer().getOriginalRole(), difficulty, selectedClass);
    }

    public void returnToMenu() {
        close();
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
