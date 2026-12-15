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
import game.gui.view.SetupView;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.event.EventHandler;
import game.gui.sound.Sound;
import game.gui.Settings;
import javafx.util.Duration;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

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
    private final MatchOptions options;
    private final MatchRecord record = new MatchRecord();
    private boolean paused;
    private final GameView view;
    private Decision thinking;
    private boolean closed;
    private final EventHandler<WindowEvent> hidden = event -> close();

    /** A null difficulty means local two-player. */
    public static void start(Stage stage, Role side, Difficulty difficulty) {
        start(stage, side, difficulty, null);
    }

    public static void start(Stage stage, Role side, Difficulty difficulty, MonsterClass selectedClass) {
        start(stage, new MatchOptions(side, selectedClass, null, difficulty, false));
    }

    public static boolean start(Stage stage, MatchOptions options) {
        try {
            var setup = options.setup(ThreadLocalRandom.current().nextLong());
            new GameController(stage, new Game(Content.load(), setup), options, ThreadLocalRandom.current().nextLong());
            return true;
        } catch (IOException | IllegalArgumentException ex) {
            showError(stage, "Failed to load game data:\n" + ex.getMessage());
            return false;
        }
    }

    GameController(Stage stage, Game game, Difficulty difficulty) {
        this(stage, game, difficulty, ThreadLocalRandom.current().nextLong());
    }

    /** The computer's decision seed is independent of the match seed. */
    GameController(Stage stage, Game game, Difficulty difficulty, long computerSeed) {
        this(stage, game, new MatchOptions(game.getPlayer().getOriginalRole(), null, null, difficulty, false, game.getRules(), "", ""), computerSeed);
    }

    GameController(Stage stage, Game game, MatchOptions options, long computerSeed) {
        this.options = options;
        this.stage = stage;
        this.difficulty = options.difficulty();
        this.computer = difficulty == null ? null : ComputerPlayer.create(difficulty, computerSeed, Budget.INTERACTIVE);
        this.game = game;
        view = new GameView(this, game, record);
        view.show(stage);
        stage.addEventHandler(WindowEvent.WINDOW_HIDDEN, hidden);
        Sound.PLAYER.silenceEffects();
        Sound.PLAYER.match(true);
        refresh();
    }

    public String seatName(Player seat) { return options.seat(seat == firstSeat()); }

    public Player firstSeat() {
        return options.rivalOpens() ? game.getOpponent() : game.getPlayer();
    }

    public Player secondSeat() {
        return options.rivalOpens() ? game.getPlayer() : game.getOpponent();
    }

    public boolean isComputerTurn() {
        return computer != null && game.getCurrent() == secondSeat() && game.getWinner() == null;
    }

    /** The computer difficulty, or null in local two-player. */
    public Difficulty getDifficulty() { return difficulty; }

    /** True while this controller's match is the one on screen. */
    private boolean current() { return !closed && stage.isShowing() && view.isShowing(); }

    /** Enables the human's legal actions, or starts the computer's next single command. */
    private void refresh() {
        view.refresh();
        if (isComputerTurn()) think();
    }

    private void think() {
        Decision decision = computer.prepare(game);   // copies the visible state on the JavaFX thread
        Game.Command template = game.command(ROLL);
        computerDelay.setOnFinished(null);
        thinking = decision;
        long started = System.nanoTime();
        CompletableFuture.supplyAsync(decision::decide, THINKER)
                .exceptionally(failure -> null)
                .thenAccept(action -> Platform.runLater(() -> {
                    if (thinking != decision || decision.isCancelled() || closed) return;
                    Game.Command command = new Game.Command(template.actor(), template.turn(),
                            action == null ? Decision.fallback(game) : action);
                    Duration delay = STEP.divide(Math.max(1, Settings.CURRENT.pace.rate));
                    Duration left = delay.subtract(Duration.millis((System.nanoTime() - started) / 1e6));
                    computerDelay.setDuration(left.greaterThan(Duration.ZERO) ? left : Duration.ONE);
                    computerDelay.setOnFinished(event -> {
                        if (thinking != decision || !current()) return;
                        thinking = null;
                        apply(command);
                    });
                    if (!paused) computerDelay.playFromStart();
                }));
    }

    /** Retain an in-flight decision and its remaining presentation delay across a pause. */
    public void pause() {
        if (paused || !current()) return;
        paused = true;
        record.stopClock();
        computerDelay.pause();
        view.pauseEffects();
    }

    public void resume() {
        if (!paused || !current()) return;
        paused = false;
        record.resumeClock();
        view.resumeEffects();
        if (thinking != null && computerDelay.getOnFinished() != null) computerDelay.play();
    }

    /** Stops any pending computer work for this match; its answer will be discarded. */
    private void close() {
        if (closed) return;
        closed = true;
        stage.removeEventHandler(WindowEvent.WINDOW_HIDDEN, hidden);
        view.cancelEffects();
        Sound.PLAYER.silenceEffects();
        Sound.PLAYER.match(false);
        computerDelay.stop();
        if (thinking != null) thinking.cancel();
        thinking = null;
    }

    public void handlePlayCard() { human(PLAY_CARD); }
    public void handleTrade() { human(TRADE_CARD); }
    public void handleUsePowerup() { human(POWER); }
    public void handleRollDice() { human(ROLL); }
    public void handleMove() { human(MOVE); }
    public void handleBrake() { human(BRAKE); }

    private void human(Game.Action action) {
        if (!paused && !view.resolving() && !isComputerTurn() && current() && game.can(action)) apply(game.command(action));
    }

    private void apply(Game.Command command) {
        Game.Result result = game.submit(command);
        if (!result.accepted()) {
            showError(stage, result.rejection().name().replace('_', ' '));
            return;
        }
        record.record(result.events());
        view.play(result, this::settled);
    }

    boolean resolving() { return view.resolving(); }

    private void settled() {
        if (!current()) return;
        if (game.getWinner() != null) {
            record.stopClock();
            close();
            new GameOverView(stage, game, record, this);
            return;
        }
        refresh();
    }

    public void restartGame() {
        if (start(stage, options)) {
            close();
            Sound.PLAYER.match(true);
        }
    }

    public void changeSetup() {
        close();
        new SetupView(stage, options);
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
