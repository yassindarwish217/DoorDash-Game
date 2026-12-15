package game.gui.view;

import game.engine.Game;
import game.gui.sound.Sound;
import game.engine.Player;
import game.gui.controller.GameController;
import game.gui.controller.MatchRecord;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static game.engine.GameEvent.Kind.*;
import static game.gui.factory.Factory.*;

public final class GameOverView {
    public GameOverView(Stage stage, Game game, MatchRecord record, GameController controller) {
        Player winner = game.getWinner();
        var duration = record.played();
        String time = "%d:%02d".formatted(duration.toMinutes(), duration.toSecondsPart());
        GridPane scores = new GridPane();
        scores.setHgap(34);
        scores.setVgap(12);
        scores.setAlignment(Pos.CENTER);
        scores.getStyleClass().add("scoreboard");
        var first = controller.firstSeat();
        var second = controller.secondSeat();
        scores.addRow(0, label("Final score", "detail"), label(first.getName(), "name"), label(second.getName(), "name"));
        score(scores, "Cell / 99", first.getPosition(), second.getPosition());
        score(scores, "Energy", first.getEnergy(), second.getEnergy());
        score(scores, "Cards drawn", record.count(first, DRAW), record.count(second, DRAW));
        if (game.getRules().holdsCards()) {
            score(scores, "Cards played", record.count(first, PLAY), record.count(second, PLAY));
            score(scores, "Cards traded", record.count(first, TRADE), record.count(second, TRADE));
        }
        score(scores, "Powers used", record.count(first, POWER), record.count(second, POWER));
        score(scores, "Doors opened", record.count(first, DOOR), record.count(second, DOOR));
        Button rematch = button("Play again", "primary", controller::restartGame);
        rematch.setDefaultButton(true);
        String name = controller.seatName(winner);
        VBox heading = new VBox(6, label(name.equals("You") ? "You win!" : name + " wins!", "hero"),
                label(game.getRules().title() + "  ·  " + winner.getName(), "detail"),
                label(game.getTurnNumber() + " turns   ·   " + time + " played", "name"));
        var champion = portrait(winner.getMonster(), 112);
        var result = plate(600, logo(game.getRules().holdsCards() ? 210 : 296), row(20, champion, heading), scores,
                row(12, rematch, button("Change setup", "secondary-action", controller::changeSetup),
                        button("Home", "secondary-action", controller::returnToMenu)));
        show(stage, new StackPane(result), false);
        celebrate(champion);
        var sound = Sound.PLAYER;
        sound.cue(controller.getDifficulty() != null && winner == second ? Sound.Cue.DEFEAT : Sound.Cue.VICTORY);
        rematch.requestFocus();
    }

    private static void score(GridPane grid, String metric, long first, long second) {
        grid.addRow(grid.getRowCount(), label(metric, "secondary"), label(Long.toString(first), "name"),
                label(Long.toString(second), "name"));
    }
}
