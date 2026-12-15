package game.gui.view;

import game.engine.*;
import game.engine.monsters.Dasher;
import game.engine.monsters.MultiTasker;
import game.gui.controller.GameController;
import game.gui.controller.MatchRecord;
import game.gui.factory.*;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.EnumSet;

import static game.engine.Game.Action.*;
import static game.gui.Settings.CURRENT;
import static game.gui.factory.Factory.*;

/** The board, two seat rails and a single modal layer share one resizable scene. */
public final class GameView {
    private final GameController controller;
    private final Game game;
    private final MatchRecord record;
    private final BorderPane table = new BorderPane();
    private final StackPane root = new StackPane(table);
    private final Label turn = label("", "heading");
    private final Label die = label("", "turn");
    private final Label prompt = wrapped("", "reason");
    private final Label card = wrapped("Cards resolve when you land on a gold tile.", "secondary");
    private final Button deck = button("", "small", this::cards);
    private final Label recent = wrapped("The race begins at cell 0.", "secondary");
    private final RaceBoard board;
    private final PortraitPanel first;
    private final PortraitPanel second;
    private final Button roll;
    private final Button power;
    private final Button move;
    private final Button brake;
    private final Button tactics = button("Cards  T", "small", this::tactics);
    private final Button history;
    private final Button pause;
    private final HBox actions = row(8);
    private final Button skip = button("Skip FX  F", "small", this::skip);
    private final TurnPlayback playback;
    private final EnumSet<KeyCode> pressed = EnumSet.noneOf(KeyCode.class);
    private Game.Choice shownChoice;
    private Stage stage;
    private Node previousFocus;
    private StackPane dialog;

    public GameView(GameController controller, Game game, MatchRecord record) {
        this.controller = controller;
        this.game = game;
        this.record = record;
        if (game.getTurnNumber() > 1) recent.setText("Match in progress.");
        board = new RaceBoard(game, this::inspect);
        first = new PortraitPanel(controller.firstSeat(), game.getRules(), controller.seatName(controller.firstSeat()));
        second = new PortraitPanel(controller.secondSeat(), game.getRules(), controller.seatName(controller.secondSeat()));
        roll = button("", "primary", controller::handleRollDice);
        power = button("Power  P", "power", controller::handleUsePowerup);
        move = button("", "move", controller::handleMove);
        brake = button("", "brake", controller::handleBrake);
        history = button("History  H", "small", this::history);
        pause = button("Pause  Esc", "small", this::pause);
        skip.setDisable(true);
        skip.setAccessibleText("Skip animation, F");
        playback = new TurnPlayback(game, board, controller.firstSeat(), first, second, die, prompt, deck, root);
    }

    public void show(Stage stage) {
        this.stage = stage;
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        HBox header = row(18, logo(144), label(game.getRules().title(), "detail"), gap, turn, skip, fullscreen(stage), pause);
        header.getStyleClass().add("match-header");
        table.setTop(header);
        actions.getStyleClass().add("actions");
        deck.setGraphic(Symbol.CARD.draw(20));
        VBox controls = plate(Double.MAX_VALUE, die, actions, prompt);
        Node archive = game.getRules().holdsCards() ? row(8, tactics, history) : history;
        VBox log = plate(Double.MAX_VALUE, deck, card, archive, recent);
        controls.getStyleClass().add("console");
        log.getStyleClass().add("console");
        VBox left = rail(first, controls);
        VBox right = rail(second, log);
        HBox center = row(14, left, board, right);
        HBox.setHgrow(board, Priority.ALWAYS);
        center.setPadding(new Insets(8, 16, 12, 16));
        center.setMaxWidth(1840);
        table.setCenter(center);
        table.heightProperty().addListener((obs, old, height) ->
                table.pseudoClassStateChanged(javafx.css.PseudoClass.getPseudoClass("compact"), height.doubleValue() < 690));
        showTable();
    }

    private void showTable() {
        Factory.show(stage, root, true);
        pressed.clear();
        var world = stage.getScene().getRoot();
        world.addEventFilter(KeyEvent.KEY_PRESSED, this::shortcut);
        world.addEventFilter(KeyEvent.KEY_RELEASED, e -> pressed.remove(e.getCode()));
    }

    private VBox rail(PortraitPanel player, VBox console) {
        VBox rail = new VBox(14, player, console);
        rail.setAlignment(Pos.CENTER);
        rail.prefWidthProperty().bind(Bindings.min(338, root.widthProperty().multiply(.222)));
        player.prefHeightProperty().bind(Bindings.min(380, root.heightProperty().multiply(.47)));
        console.prefHeightProperty().bind(Bindings.min(218, root.heightProperty().multiply(.28)));
        rail.setMinWidth(246);
        rail.setMaxWidth(Region.USE_PREF_SIZE);
        return rail;
    }

    public boolean isShowing() {
        return root.getScene() != null;
    }

    public boolean resolving() { return playback.busy(); }
    public void pauseEffects() { playback.pause(); }
    public void resumeEffects() { playback.resume(); }
    public void cancelEffects() { playback.cancel(); }
    private void skip() { if (dialog == null) playback.skip(); }

    public void play(Game.Result result, Runnable done) {
        if (shownChoice != null) {
            board.tile(shownChoice.moveDestination()).clearChoice();
            board.tile(shownChoice.brakeDestination()).clearChoice();
        }
        actions.setDisable(true);
        tactics.setDisable(true);
        skip.setDisable(CURRENT.reduced);
        playback.play(result, () -> {
            skip.setDisable(true);
            actions.setDisable(false);
            tactics.setDisable(false);
            present(result);
            done.run();
        });
    }

    private void present(Game.Result result) {
        if (result.drawn() != null) {
            var drawn = result.drawn();
            String source = result.events().stream().filter(e -> e.kind() == GameEvent.Kind.DRAW)
                    .findFirst().orElseThrow().subject();
            card.setText(source + " drew " + drawn.getName() + "\n" + game.getRules().description(drawn));
        }
        for (GameEvent event : result.events()) {
            if (event.kind() == GameEvent.Kind.TURN || event.kind() == GameEvent.Kind.CHOICE) continue;
            if (event.subject().equals(game.getPlayer().getName()) || event.subject().equals(game.getOpponent().getName()))
                recent.setText(MatchRecord.describe(event));
        }
    }

    public void refresh() {
        board.update(game);
        Player actor = game.getCurrent();
        first.update(actor == controller.firstSeat());
        second.update(actor == controller.secondSeat());
        turn.setText("Turn " + game.getTurnNumber() + "   ·   " + actor.getName());
        int last = game.getLastDiceRoll();
        die.setText(last == 0 ? "Ready to roll" : "Last roll   " + last);
        die.setGraphic(last == 0 ? null : Symbol.die(last, 26));
        deck.setText("Cards  C   ·   " + game.getBoard().cardsRemaining() + " left");
        if (game.getRules().holdsCards()) {
            card.setText(slot(controller.firstSeat()) + "\n" + slot(controller.secondSeat()));
            boolean available = game.can(PLAY_CARD) && !controller.isComputerTurn();
            tactics.setText(available ? "Use card  T" : "Hand  T");
            tactics.pseudoClassStateChanged(javafx.css.PseudoClass.getPseudoClass("playable"), available);
        }
        boolean cpu = controller.isComputerTurn();
        boolean focusAction = actions.getChildren().isEmpty() || actions.getChildren().stream().anyMatch(Node::isFocused);
        Game.Choice choice = game.getChoice();
        shownChoice = choice;
        if (choice == null) {
            roll.setText(actor.isFrozen() ? "Skip  R" : game.recharging(actor) ? "Charge  R" : "Roll  R");
            if (roll.getParent() == null) actions.getChildren().setAll(roll, power);
            roll.setDisable(cpu || !game.can(ROLL));
            power.setDisable(cpu || !game.can(POWER));
            prompt.setText(powerReason(actor));
        } else {
            move.setText("Move " + choice.moveDestination() + "  M");
            brake.setText("Brake " + choice.brakeDestination() + "  B");
            if (move.getParent() == null) actions.getChildren().setAll(move, brake);
            move.setDisable(cpu || !game.can(MOVE));
            brake.setDisable(cpu || !game.can(BRAKE));
            prompt.setText(choice.moveRoute().size() > 1 || choice.brakeRoute().size() > 1
                    ? "Move via " + route(choice.moveRoute()) + "   ·   Brake via " + route(choice.brakeRoute())
                    : "Move the full distance or brake one cell early.");
        }
        if (cpu) {
            if (focusAction) pause.requestFocus();
            prompt.setText("Computer (" + controller.getDifficulty() + ") is thinking…");
        } else if (focusAction) {
            (choice == null ? roll : move).requestFocus();
        }
    }

    private String route(java.util.List<Integer> cells) {
        return cells.stream().map(String::valueOf).collect(java.util.stream.Collectors.joining(" → "));
    }

    private String powerReason(Player actor) {
        Rules rules = game.getRules();
        if (actor.isFrozen()) return "Frozen. Skip this turn to thaw.";
        String step = game.recharging(actor) ? "Charge +" + rules.finishRecharge() + " at the finish. " : "";
        if (game.can(PLAY_CARD)) return step + "T opens your card. "
                + (game.recharging(actor) ? "Charge" : "Roll") + " to keep it.";
        if (game.recharging(actor) && game.can(POWER) && (actor.getMonster() instanceof Dasher
                || actor.getMonster() instanceof MultiTasker))
            return step + "Speed powers cannot help here.";
        if (game.actionUsed()) return step + "Pre-roll action used.";
        Game.Rejection reason = game.rejection(game.command(POWER));
        if (reason == Game.Rejection.INSUFFICIENT_ENERGY)
            return step + "Need " + (rules.powerupCost() - actor.getEnergy()) + " more energy for your power.";
        return step + ClassGuide.of(actor.getMonster().type(), rules).power() + " costs " + rules.powerupCost() + " energy.";
    }

    private void shortcut(KeyEvent event) {
        if (event.isAltDown() || event.isMetaDown() || event.isControlDown()) return;
        if (switch (event.getCode()) {
            case R, M, B, P, F, T, ENTER, SPACE, ESCAPE -> !pressed.add(event.getCode());
            default -> false;
        }) {
            event.consume();
            return;
        }
        if (dialog != null) {
            if (event.getCode() == KeyCode.ESCAPE) {
                dismiss();
                event.consume();
            }
            return;
        }
        switch (event.getCode()) {
            case ESCAPE -> pause();
            case F -> skip();
            case H -> history();
            case C -> cards();
            case T -> tactics();
            case R -> controller.handleRollDice();
            case P -> controller.handleUsePowerup();
            case M -> controller.handleMove();
            case B -> controller.handleBrake();
            default -> { return; }
        }
        event.consume();
    }

    private void pause() {
        var resume = button("Resume", "primary", this::dismiss);
        var restart = button("Restart match", "secondary-action", controller::restartGame);
        var setup = button("Change setup", "secondary-action", controller::changeSetup);
        var help = button("How to play", "secondary-action", () -> {
            StartView.instructions(stage, game.getRules(), () -> {
                showTable();
                resume.requestFocus();
            });
        });
        var settings = button("Sound & motion", "secondary-action", () ->
                SettingsView.open(stage, () -> {
                    showTable();
                    resume.requestFocus();
                }));
        open(plate(482, label("Match paused", "hero"), turnCopy(), resume, settings, row(10, restart, setup),
                row(10, help, button("Home", "secondary-action", controller::returnToMenu),
                        button("Quit", "secondary-action", stage::close))), resume);
    }

    private Label turnCopy() {
        return label(turn.getText(), "detail");
    }

    private String slot(Player player) {
        return player.getName() + " · " + (player.heldCard() == null ? "Empty" : player.heldCard().getName());
    }

    private void tactics() {
        if (!game.getRules().holdsCards() || resolving()) return;
        var actor = game.getCurrent();
        var other = actor == game.getPlayer() ? game.getOpponent() : game.getPlayer();
        var back = button("Back to match", "secondary-action", this::dismiss);
        var play = button("Play card", "primary", () -> {
            dismiss();
            controller.handlePlayCard();
        });
        var trade = button("Trade +" + game.getRules().cardTrade(), "move", () -> {
            dismiss();
            controller.handleTrade();
        });
        boolean available = !controller.isComputerTurn() && game.can(PLAY_CARD);
        play.setDisable(!available);
        trade.setDisable(!available);
        String hint = actor.heldCard() == null ? "Draw at a gold tile to fill this slot."
                : game.getRules().description(actor.heldCard());
        String reason = available ? "Play now or trade for energy. Roll to keep the card."
                : controller.isComputerTurn() ? "Computer turn. Both cards are public."
                : actor.isFrozen() ? "Frozen. Skip the turn to thaw."
                : game.getChoice() != null ? "Choose Move or Brake. Cards are used before rolling."
                : game.actionUsed() ? "You already used your pre-roll action." : "Your slot is empty.";
        open(plate(540, label("Strategy · Public cards", "hero"), turnCopy(),
                status(slot(actor), Symbol.CARD), wrapped(hint, "name"),
                row(12, play, trade), wrapped(reason, "turn"),
                wrapped("One power or card action before rolling. If your slot is full, a new draw takes effect immediately.", "secondary"),
                label(slot(other), "detail"), back), available ? play : back);
    }

    private void cards() {
        var back = button("Back to match", "primary", this::dismiss);
        VBox list = new VBox(12);
        game.getBoard().getCardDistribution().stream().distinct().forEach(definition -> {
            Label name = label(definition.getName(), "detail");
            name.setMinWidth(170);
            HBox line = row(12, name, wrapped(game.getRules().description(definition), "explanation"));
            line.setAlignment(Pos.CENTER_LEFT);
            list.getChildren().add(line);
        });
        open(plate(624, label(game.getRules().title() + " cards", "hero"),
                wrapped(game.getRules().holdsCards() ? "Hold one public card each. Extra draws resolve immediately." : "Land on a gold card to draw. The effect happens immediately.", "secondary"),
                list, back), back);
    }

    private void history() {
        TextArea body = new TextArea(record.history());
        body.setEditable(false);
        body.setWrapText(true);
        body.setPrefHeight(380);
        body.setAccessibleText("Match history");
        var back = button("Back to match", "primary", this::dismiss);
        open(plate(672, label("Match history", "hero"), turnCopy(), body, back), back);
        root.applyCss();
        root.layout();
        body.positionCaret(body.getLength());
        body.setScrollTop(Double.MAX_VALUE);
    }

    private void inspect(String detail) {
        var back = button("Back to match", "primary", this::dismiss);
        open(plate(480, label("Cell details", "hero"), wrapped(detail, "inspection"), back), back);
    }

    private void open(VBox panel, Button focus) {
        if (dialog != null) return;
        previousFocus = root.getScene().getFocusOwner();
        controller.pause();
        table.setDisable(true);
        dialog = new StackPane(panel);
        dialog.getStyleClass().add("curtain");
        root.getChildren().add(dialog);
        focus.requestFocus();
    }

    private void dismiss() {
        root.getChildren().remove(dialog);
        dialog = null;
        table.setDisable(false);
        controller.resume();
        if (previousFocus != null && !previousFocus.isDisabled()) previousFocus.requestFocus();
        else pause.requestFocus();
    }
}
