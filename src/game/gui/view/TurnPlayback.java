package game.gui.view;

import game.engine.*;
import game.engine.cells.DoorCell;
import game.engine.cells.MonsterCell;
import game.gui.controller.MatchRecord;
import game.gui.factory.*;
import game.gui.sound.Sound.Cue;
import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.effect.Effect;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

import static game.engine.GameEvent.Kind.*;
import static game.gui.Settings.CURRENT;
import static game.gui.factory.Factory.*;
import static game.gui.sound.Sound.PLAYER;

/** Plays facts from one accepted command. Only the controller can submit another command. */
final class TurnPlayback {
    private final Game game;
    private final RaceBoard board;
    private final PortraitPanel first, second;
    private final Player firstSeat;
    private final Label die, prompt;
    private final Button deck;
    private final StackPane badge = new StackPane();
    private final Label title = label("", "name");
    private final Label detail = wrapped("", "secondary");
    private final VBox toast = plate(324, badge, title, detail);
    private Sequence active;
    private Node token, partner;
    private Node lit;
    private Effect previousEffect;
    private DropShadow halo;
    private int face;

    TurnPlayback(Game game, RaceBoard board, Player firstSeat, PortraitPanel first, PortraitPanel second,
                 Label die, Label prompt, Button deck, StackPane root) {
        this.game = game;
        this.board = board;
        this.firstSeat = firstSeat;
        this.first = first;
        this.second = second;
        this.die = die;
        this.deck = deck;
        this.prompt = prompt;
        toast.setSpacing(8);
        toast.setMouseTransparent(true);
        toast.setId("event");
        toast.setAlignment(Pos.CENTER);
        toast.setVisible(false);
        root.getChildren().add(toast);
    }

    boolean busy() { return active != null; }
    void pause() { if (busy()) active.pause(); }
    void resume() {
        if (!busy()) return;
        if (CURRENT.reduced) skip();
        else {
            active.setRate(CURRENT.pace.rate);
            active.play();
        }
    }

    void cancel() {
        if (!busy()) return;
        Sequence old = active;
        active = null;
        old.setOnFinished(null);
        old.stop();
        clear();
    }

    void skip() {
        if (!busy()) return;
        Runnable done = active.done;
        cancel();
        PLAYER.silenceEffects();
        done.run();
    }

    void play(Game.Result result, Runnable done) {
        List<Beat> beats = new ArrayList<>();
        var events = result.events();
        for (int i = 0; i < events.size(); i++) {
            GameEvent e = events.get(i);
            Player who = player(e.subject());
            if (who == null) continue; // station ledger entries stay in History
            switch (e.kind()) {
                case CHOICE -> { } // Persistent route buttons are the feedback.
                case ROLL -> beats.add(new Beat(e, 410, Cue.DICE));
                case MOVE -> beats.add(new Beat(e, Math.max(140, 94 * (e.after() - e.before())), null));
                case SWAP -> {
                    beats.add(new Beat(e, 510, Cue.CARD));
                    if (i + 1 < events.size() && events.get(i + 1).kind() == SWAP) i++;
                }
                case RESET, TRANSPORT -> beats.add(new Beat(e, 365, e.after() < e.before() ? Cue.LOSS : Cue.GAIN));
                case REWARD, RECHARGE, LOSS, PAYMENT, TRANSFER -> {
                    // A chain steal can have many consecutive station credits for the same racer.
                    if (e.kind() == TRANSFER && !beats.isEmpty()) {
                        var previous = beats.get(beats.size() - 1).event;
                        if (previous.kind() == TRANSFER && previous.subject().equals(e.subject())
                                && previous.after() == e.before()) {
                            beats.remove(beats.size() - 1);
                            e = new GameEvent(TRANSFER, e.subject(), previous.before(), e.after(), "Chain steal");
                        }
                    }
                    beats.add(new Beat(e, 310, e.after() > e.before() ? Cue.GAIN : Cue.LOSS));
                }
                case HOLD -> { } // The reveal and persistent slot show the held card.
                case PLAY, TRADE -> beats.add(new Beat(e, 560, Cue.CARD));
                case DRAW -> beats.add(new Beat(e, 935, Cue.CARD));
                case RESHUFFLE -> beats.add(new Beat(e, 270, Cue.CARD));
                case DOOR -> beats.add(new Beat(e, 430, Cue.DOOR));
                case ENCOUNTER, POWER -> beats.add(new Beat(e, 470, Cue.POWER));
                case SHIELD, FREEZE -> beats.add(new Beat(e, 470, e.after() == 0 ? Cue.BREAK : Cue.SHIELD));
                case SKIP, BLOCK, BLOCKED -> beats.add(new Beat(e, 430, Cue.BREAK));
                case SPEED, CONFUSION -> {
                    if (e.after() >= e.before() || e.after() == 0 && e.kind() == CONFUSION)
                        beats.add(new Beat(e, 285, null));
                }
                case TURN -> beats.add(new Beat(e, 255, Cue.TURN));
                case WIN -> beats.add(new Beat(e, 620, null));
            }
        }
        if (CURRENT.reduced || beats.isEmpty()) {
            beats.stream().filter(b -> b.cue != null && b.event.kind() != TURN).findFirst()
                    .ifPresent(b -> PLAYER.cue(b.cue));
            done.run();
            return;
        }
        active = new Sequence(beats, result, done);
        active.setRate(CURRENT.pace.rate);
        active.playFromStart();
    }

    private Player player(String name) {
        if (game.getPlayer().getName().equals(name)) return game.getPlayer();
        if (game.getOpponent().getName().equals(name)) return game.getOpponent();
        return null;
    }

    private Player other(Player p) { return p == game.getPlayer() ? game.getOpponent() : game.getPlayer(); }
    private PortraitPanel panel(Player p) { return p == firstSeat ? first : second; }
    private record Beat(GameEvent event, int millis, Cue cue) {}

    /** One clock, including on a late pulse. Finish crossed beats in order without scheduling timers. */
    private final class Sequence extends Transition {
        final List<Beat> beats;
        final Game.Result result;
        final Runnable done;
        final int duration;
        int index, elapsed, lastCell;
        boolean entered;

        Sequence(List<Beat> beats, Game.Result result, Runnable done) {
            this.beats = beats;
            this.result = result;
            this.done = done;
            duration = beats.stream().mapToInt(Beat::millis).sum();
            setCycleDuration(Duration.millis(duration));
            setInterpolator(Interpolator.LINEAR);
            setOnFinished(event -> {
                if (active != this) return;
                active = null;
                clear();
                done.run();
            });
        }

        @Override protected void interpolate(double fraction) {
            if (active != this) return;
            double time = fraction * duration;
            while (index < beats.size()) {
                Beat beat = beats.get(index);
                GameEvent e = beat.event;
                Player p = player(e.subject());
                if (!entered) {
                    begin(beat, p);
                    lastCell = -1;
                    entered = true;
                }
                double t = Math.min(1, (time - elapsed) / beat.millis);
                if (e.kind() == MOVE && e.after() > e.before()) {
                    double offset = (e.after() - e.before()) * t;
                    int cell = Math.min(e.after() - 1, e.before() + (int) offset);
                    if (lastCell != cell && getRate() <= 2 && (cell - e.before()) % 2 == 0)
                        PLAYER.cue(cell % 4 < 2 ? Cue.STEP : Cue.STEP_LOW);
                    if (lastCell != cell) panel(p).displayPosition(cell);
                    lastCell = cell;
                    board.fly(token, cell, cell + 1, offset + e.before() - cell, -6);
                } else frame(e, p, t, result);
                if (t < 1) return;
                if (token != null) {
                    board.land(token, p, e.after());
                    panel(p).displayPosition(e.after());
                }
                if (partner != null) {
                    board.land(partner, other(p), e.before());
                    panel(other(p)).displayPosition(e.before());
                }
                clear();
                entered = false;
                elapsed += beat.millis;
                index++;
            }
        }
    }

    private void clear() {
        if (lit != null) lit.setEffect(previousEffect);
        previousEffect = halo = null;
        lit = null;
        token = partner = null;
        die.setRotate(0);
        toast.setVisible(false);
        badge.getChildren().clear();
    }

    private void glow(Node node, String color) {
        lit = node;
        previousEffect = lit.getEffect();
        halo = new DropShadow(22, Color.web(color));
        halo.setSpread(.55);
        lit.setEffect(halo);
    }

    private void announce(Node art, String top, String text) {
        badge.getChildren().setAll(art);
        title.setText(top);
        detail.setText(text);
        detail.setManaged(!text.isEmpty());
        toast.setVisible(true);
    }

    private void begin(Beat beat, Player p) {
        var e = beat.event;
        if (beat.cue != null) PLAYER.cue(beat.cue);
        prompt.setText(MatchRecord.describe(e));
        toast.pseudoClassStateChanged(javafx.css.PseudoClass.getPseudoClass("card"), e.kind() == DRAW);
        String name = p.getName();
        switch (e.kind()) {
            case ROLL -> {
                face = 0;
                die.setText("Rolling…");
                prompt.setText(name + " rolls");
            }
            case MOVE, TRANSPORT, RESET, SWAP -> {
                if (e.after() == e.before()) break;
                token = board.lift(p, e.before());
                if (e.kind() == SWAP) partner = board.lift(other(p), e.after());
                if (e.kind() == TRANSPORT) glow(board.tile(e.before()), e.after() > e.before() ? "#62ffff" : "#ff5976");
            }
            case REWARD, RECHARGE, LOSS, PAYMENT, TRANSFER ->
                    glow(panel(p), e.after() > e.before() ? "#50ffef" : "#ff7286");
            case PLAY, TRADE -> announce(Symbol.CARD.draw(54), e.detail(),
                    name + (e.kind() == PLAY ? " played a card" : " traded a card"));
            case DRAW -> {
                deck.setText("Cards  C   ·   " + e.after() + " left");
                prompt.setText(name + " draws a card");
                announce(Symbol.CARD.draw(58), name + " draws…", "");
            }
            case DOOR -> {
                var door = (DoorCell) game.getBoard().getCellByIndex(e.before());
                glow(board.tile(e.before()), "#ffd25e");
                announce((door.getRole() == Role.SCARER ? Symbol.SCARER : Symbol.LAUGHER).draw(52),
                        e.detail(), "Cell " + e.before() + "  ·  Door opened");
            }
            case ENCOUNTER -> {
                var station = (MonsterCell) game.getBoard().getCellByIndex(e.before());
                announce(portrait(station.getCellMonster().getMonster(), 68), e.detail(), "Station encounter");
            }
            case POWER -> announce(Symbol.ability(p.getMonster().type()).draw(54),
                    ClassGuide.of(p.getMonster().type(), game.getRules()).power(), name + "  ·  " + e.detail());
            case FREEZE, SKIP -> announce(Symbol.FROST.draw(54), name, e.kind() == SKIP ? "Thawed" : "Frozen  ·  Skip next turn");
            case SHIELD, BLOCK -> announce(Symbol.SHIELD.draw(54), name,
                    e.kind() == BLOCK ? "Shield blocked the hit" : e.detail());
            case BLOCKED -> announce(Symbol.SPENT.draw(46), "Move blocked", e.detail());
            case CONFUSION -> announce(Symbol.SCRAMBLE.draw(46), name, e.detail());
            case SPEED -> announce(Symbol.RUSH.draw(46), name, e.after() + " boosted moves");
            case RESHUFFLE -> announce(Symbol.CARD.draw(46), "Deck refilled", "");
            case TURN -> {
                glow(panel(p), "#ffcf69");
                prompt.setText(name + " takes the next turn");
            }
            case WIN -> announce(Symbol.FINISH.draw(62), name + " wins!", "Finish reached");
            default -> { }
        }
    }

    private void frame(GameEvent e, Player p, double t, Game.Result result) {
        double wave = Math.sin(Math.PI * t);
        if (halo != null) halo.setRadius(10 + 18 * wave);
        if (toast.isVisible()) {
            toast.setOpacity(Math.min(1, Math.min(.4 + t * 6, (1 - t) * 9)));
            toast.setTranslateY(14 * Math.pow(1 - t, 4));
            double size = 1 + .09 * wave;
            badge.setScaleX(size);
            badge.setScaleY(size);
            badge.setRotate(0);
            badge.setOpacity(1);
        }
        switch (e.kind()) {
            case ROLL -> {
                int next = t < .72 ? 1 + ((int) (t * 10) + e.after()) % 6 : e.after();
                if (next != face) die.setGraphic(Symbol.die(next, 30));
                face = next;
                die.setRotate(9 * Math.sin(5 * Math.PI * t) * (1 - t));
                if (t >= .72) die.setText("Rolled   " + e.after());
            }
            case REWARD, RECHARGE, LOSS, PAYMENT, TRANSFER ->
                    panel(p).displayEnergy(e.before() + (int) Math.round((e.after() - e.before()) * t));
            case TRANSPORT, RESET, SWAP -> {
                if (token == null) break;
                board.fly(token, e.before(), e.after(), t, partner == null ? 0 : 28);
                if (partner != null) board.fly(partner, e.after(), e.before(), t, 28);
                if (e.kind() == TRANSPORT && e.after() < e.before()) token.setRotate(28 * wave);
            }
            case DRAW -> {
                badge.setScaleX(Math.abs(Math.cos(Math.PI * Math.min(1, t * 2.3))));
                if (t > .22 && !detail.isManaged()) {
                    prompt.setText(MatchRecord.describe(e));
                    announce(Symbol.CARD.draw(58), (p.heldCard() == result.drawn()
                            && result.events().stream().anyMatch(event -> event.kind() == HOLD) ? "Held · " : "")
                            + e.detail(), game.getRules().description(result.drawn()));
                }
            }
            case DOOR -> badge.setScaleX(1 - .22 * wave);
            case FREEZE, SHIELD, SKIP, BLOCK -> {
                boolean breaking = e.after() == 0;
                double size = breaking ? 1 + .55 * t : .35 + .65 * Math.min(1, 2.3 * t);
                badge.setScaleX(size);
                badge.setScaleY(size);
                badge.setRotate((breaking ? -28 : 24) * wave);
                if (breaking) badge.setOpacity(1 - t * t);
            }
            case WIN -> badge.setRotate(15 * Math.sin(2 * Math.PI * t));
            default -> { }
        }
    }
}
