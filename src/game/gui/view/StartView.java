package game.gui.view;

import game.engine.Rules;
import game.engine.dataloader.DataLoader;
import game.gui.controller.MatchOptions;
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
        Button help = button("How to play", "secondary-action", () -> instructions(stage, () -> new StartView(stage)));
        Button credits = button("Credits", "secondary-action", () -> credits(stage));
        Button settings = button("Sound & motion", "secondary-action",
                () -> SettingsView.open(stage, () -> new StartView(stage)));
        Button exit = button("Exit", "secondary-action", stage::close);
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
        var title = logo(560);
        VBox menu = new VBox(20, title, crew, play, row(12, help, settings, credits, exit));
        menu.setAlignment(Pos.CENTER);
        VBox.setMargin(play, new javafx.geometry.Insets(32, 0, 0, 0));
        BorderPane root = new BorderPane(menu);
        Button full = fullscreen(stage);
        BorderPane.setAlignment(full, Pos.TOP_RIGHT);
        root.setTop(full);
        root.setPadding(new javafx.geometry.Insets(20, 24, 56, 24));
        show(stage, root, false);
        play.requestFocus();
    }

    private static void credits(Stage stage) {
        Button back = button("Home", "primary", () -> new StartView(stage));
        back.setCancelButton(true);
        VBox credits = plate(560, logo(340), label("Credits", "hero"),
                label("DoorDasH  ·  Yassin Darwish", "name"),
                label("Java, JavaFX and Maven", "secondary"),
                wrapped("Original factory art, lettering and monsters created with OpenAI Imagegen. "
                        + "JavaFX illustrations and development assistance by Codex.", "secondary"),
                wrapped("Original music and effects synthesized in Java Sound. "
                        + "Night Shift and Brass Run composed for DoorDasH with Codex.", "secondary"),
                back);
        show(stage, new StackPane(credits), false);
        back.requestFocus();
    }

    public static void instructions(Stage stage, Runnable returnToPrevious) {
        instructions(stage, Rules.CLASSIC, returnToPrevious);
    }

    public static void instructions(Stage stage, Rules r, Runnable returnToPrevious) {
        Button back = button("Back", "primary", returnToPrevious);
        back.setCancelButton(true);
        var guide = plate(780, label("How to play " + r.title(), "hero"),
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
                label("Esc  Pause or back     ·     C  Cards     ·     H  History     ·     F  Skip animation     ·     F11  Fullscreen", "detail"), back);
        guide.setSpacing(12);
        show(stage, new StackPane(guide), true);
        back.requestFocus();
    }

    private static HBox rule(Symbol icon, String text) {
        Label copy = wrapped(text, "explanation");
        copy.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(copy, Priority.ALWAYS);
        return row(16, icon.draw(28), copy);
    }
}
