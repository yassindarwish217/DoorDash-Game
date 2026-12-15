package game.gui.view;

import game.engine.Rules;
import game.engine.dataloader.DataLoader;
import game.gui.Settings;
import game.gui.controller.GameController;
import game.gui.controller.MatchOptions;
import game.progress.SavedMatch;
import game.progress.Storage;
import game.gui.factory.Symbol;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

import static game.gui.factory.Factory.*;

public final class StartView {
    public StartView(Stage stage) {
        Button play = button("Play", "play", () -> new SetupView(stage, MatchOptions.defaults()));
        play.getStyleClass().add("primary");
        play.setGraphic(Symbol.FINISH.draw(30));
        play.setDefaultButton(true);
        Runnable home = () -> new StartView(stage);
        Button help = button("How to play", "secondary-action", () -> instructions(stage, home));
        Button credits = button("Credits", "secondary-action", () -> credits(stage));
        Button settings = button("Settings", "secondary-action", () -> SettingsView.open(stage, home));
        Button stats = button("Statistics", "secondary-action", () -> ProgressViews.statistics(stage, home));
        Button goals = button("Achievements", "secondary-action", () -> ProgressViews.achievements(stage, home));
        Button exit = button("Exit", "secondary-action", stage::close);
        SavedMatch.Slot slot = SavedMatch.load();
        Button resume = button("Continue", "move", () -> GameController.resume(stage));
        resume.setId("continue");
        Label why = wrapped(continueNote(slot), slot.available() ? "detail" : "secondary");
        why.setId("continue-note");
        resume.setDisable(!slot.available());
        resume.setAccessibleText(slot.available() ? "Continue " + slot.match().label() : "Continue unavailable. " + why.getText());
        HBox crew = row(-10);
        try {
            var roster = DataLoader.readMonsters();
            for (int i = 0; i < roster.size(); i++) {
                double distance = i - (roster.size() - 1) / 2.0;
                var face = portrait(roster.get(i), 112 - Math.abs(distance) * 9);
                face.setTranslateY(3 * distance * distance);
                face.setRotate(distance * 5);
                crew.getChildren().add(face);
            }
        } catch (IOException error) {
            crew.getChildren().add(wrapped(error.getMessage(), "name"));
            play.setDisable(true);
        }
        var title = logo(520);
        VBox start = new VBox(8, row(16, play, resume), why);
        start.setAlignment(Pos.CENTER);
        VBox menu = new VBox(16, title, crew, start, row(10, help, stats, goals, settings, credits, exit));
        if (Settings.CURRENT.tutorial == Settings.Tutorial.NEW || Settings.CURRENT.tutorial == Settings.Tutorial.STARTED) {
            Button guided = button(Settings.CURRENT.tutorial == Settings.Tutorial.NEW ? "Start the guided match"
                    : "Resume learning: guided match", "small", () -> GameController.tutorial(stage));
            guided.setId("guided");
            var invite = row(12, label("New to the night shift?", "detail"), guided);
            invite.getStyleClass().add("invite");
            menu.getChildren().add(invite);
        }
        if (!Settings.CURRENT.notice().isEmpty()) menu.getChildren().add(wrapped(Settings.CURRENT.notice(), "turn"));
        menu.setAlignment(Pos.CENTER);
        menu.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        VBox.setMargin(start, new javafx.geometry.Insets(20, 0, 0, 0));
        BorderPane root = new BorderPane(menu);
        Button full = fullscreen(stage);
        BorderPane.setAlignment(full, Pos.TOP_RIGHT);
        root.setTop(full);
        root.setPadding(new javafx.geometry.Insets(20, 24, 56, 24));
        show(stage, root, false);
        grow(menu, stage);
        (slot.available() ? resume : play).requestFocus();
    }

    /** Why Continue is or is not available, in the player's words. */
    static String continueNote(SavedMatch.Slot slot) {
        if (slot.available()) return slot.match().label()
                + (slot.status() == Storage.Status.RECOVERED ? "  ·  recovered from the backup copy" : "");
        return switch (slot.status()) {
            case MISSING -> "Continue appears after you start a match: it saves after every turn and from the pause menu.";
            case NEWER -> "The saved match was made by a newer Doorway Derby and was left untouched.";
            default -> "The saved match is damaged and cannot be continued. It is kept on disk and replaced only when you save a new match.";
        };
    }

    private static void credits(Stage stage) {
        Button back = button("Home", "primary", () -> new StartView(stage));
        back.setCancelButton(true);
        VBox credits = plate(560, logo(340), label("Credits", "hero"),
                label("Doorway Derby  ·  Yassin Darwish", "name"),
                label("Java, JavaFX and Maven", "secondary"),
                wrapped("Original factory art, lettering and monsters created with OpenAI Imagegen. "
                        + "JavaFX illustrations and development assistance by Codex.", "secondary"),
                wrapped("Original music and effects synthesized in Java Sound. "
                        + "Night Shift and Brass Run composed for Doorway Derby with Codex.", "secondary"),
                back);
        show(stage, new StackPane(credits), false);
        grow(credits, stage);
        back.requestFocus();
    }

    public static void instructions(Stage stage, Runnable returnToPrevious) {
        instructions(stage, Rules.CLASSIC, returnToPrevious, true);
    }

    /** From a running match: the guided match is not offered, so the match is never abandoned by accident. */
    public static void instructions(Stage stage, Rules r, Runnable returnToPrevious) {
        instructions(stage, r, returnToPrevious, false);
    }

    public static void instructions(Stage stage, Rules r, Runnable returnToPrevious, boolean offerTutorial) {
        Button back = button("Back", "primary", returnToPrevious);
        back.setCancelButton(true);
        var guide = plate(780, label("How to play " + r.title(), "hero"),
                wrapped(modeLine(r), "secondary"),
                label("Reach cell 99 with " + r.winningEnergy() + " energy. " + (r.extraSteps() > 0 ? "Add " + r.extraSteps() + " to each move." : "Alternate turns from Start."), "name"),
                rule(Symbol.ENERGY, "Before rolling, press P to spend " + r.powerupCost()
                        + " energy on your power once. Press R to roll or skip a frozen turn."),
                rule(Symbol.RUSH, "When two routes are available, M moves the full distance and B brakes one step early. "
                        + "A blocked landing can cost you the move."),
                rule(Symbol.SCARER, "Fangs mark Scarer doors. A fresh matching door gives energy. "
                        + "The other team loses energy. An X marks a spent door."),
                rule(Symbol.LAUGHER, "Smiles mark Laugher doors. A shield blocks one loss or theft. "
                        + "Confusion temporarily reverses which doors help you."),
                rule(Symbol.BELT, "Belts carry you forward. Red warning signs send you back and cost "
                        + r.slipPenalty() + " energy. Inspect any cell for details."),
                rule(Symbol.CARD, r.holdsCards()
                        ? "Keep one public card. Extra draws resolve now. Before rolling choose power, play or trade (T) for "
                        + r.cardTrade() + " energy. Roll to save it."
                        : "Cards resolve immediately. They can swap positions, steal energy, grant a shield, "
                        + "confuse both teams or send a racer back " + r.resetSetback() + " cells."),
                rule(Symbol.FOCUS, "An allied monster grants a free power. At a rival station you lose any energy above the station’s balance."),
                rule(Symbol.FINISH, "Overshoots stop at 99. If short of energy, press R to recharge "
                        + r.finishRecharge() + " each turn. Both racers can wait there."),
                wrapped(Legend.SHORTCUTS, "detail"),
                row(12, back, button("Board legend", "secondary-action", () -> legend(stage, r, returnToPrevious, offerTutorial))));
        if (offerTutorial) {
            Button guided = button(Settings.CURRENT.tutorial == Settings.Tutorial.DONE ? "Replay guided match" : "Guided match",
                    "secondary-action", () -> GameController.tutorial(stage));
            guided.setId("guided");
            ((HBox) guide.getChildren().get(guide.getChildren().size() - 1)).getChildren().add(1, guided);
        }
        guide.setSpacing(12);
        show(stage, new StackPane(guide), true);
        grow(guide, stage);
        back.requestFocus();
    }

    /** One line on how this mode differs, for the mode instructions. */
    static String modeLine(Rules r) {
        if (r.holdsCards()) return "Strategy: one public card each. Before rolling choose one action: power, play your card, or trade it.";
        if (r.extraSteps() > 0) return "Quick Match: about three to five minutes. Every roll adds " + r.extraSteps()
                + " steps, resets are short and the energy target is lower.";
        return "Classic: the full race. Move or brake each roll; cards resolve the moment you draw them.";
    }

    static void legend(Stage stage, Rules rules, Runnable returnToPrevious, boolean offerTutorial) {
        Button back = button("Back", "primary", () -> instructions(stage, rules, returnToPrevious, offerTutorial));
        back.setCancelButton(true);
        var panel = plate(780, label("Board legend", "hero"), Legend.panel(rules), back);
        show(stage, new StackPane(panel), true);
        grow(panel, stage);
        back.requestFocus();
    }

    private static HBox rule(Symbol icon, String text) {
        Label copy = wrapped(text, "explanation");
        copy.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(copy, Priority.ALWAYS);
        return row(16, icon.draw(28), copy);
    }
}
