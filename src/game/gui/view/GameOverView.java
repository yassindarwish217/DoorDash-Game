package game.gui.view;

import game.engine.Game;
import game.engine.Player;
import game.gui.controller.GameController;
import javafx.geometry.Pos;
import game.gui.factory.Factory;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class GameOverView {

    public GameOverView(Stage stage, Game game, Player winner, GameController controller) {
        buildUI(stage, game, winner, controller);
    }

    private void buildUI(Stage stage, Game game, Player winner, GameController controller) {
        VBox root = new VBox(16);
        root.setAlignment(Pos.CENTER);
        root.setMaxSize(572, Region.USE_PREF_SIZE);
        root.getStyleClass().add("plate");

        // Final energies
        Player player   = game.getPlayer();
        Player opponent = game.getOpponent();

        GridPane energyGrid = new GridPane();
        energyGrid.setHgap(30);
        energyGrid.setVgap(8);
        energyGrid.setAlignment(Pos.CENTER);
        energyGrid.getStyleClass().add("guide");

        addEnergyRow(energyGrid, 0, "Monster", "Role", "Final Energy", "Position", true);
        addEnergyRow(energyGrid, 1, player.getName(), player.getOriginalRole().toString(),
                     String.valueOf(player.getEnergy()), "Cell " + player.getPosition(), false);
        addEnergyRow(energyGrid, 2, opponent.getName(), opponent.getOriginalRole().toString(),
                     String.valueOf(opponent.getEnergy()), "Cell " + opponent.getPosition(), false);

        Button playAgainBtn = Factory.button("Play Again", "primary", controller::restartGame);
        Button menuButton = Factory.button("Change side or mode", "secondary-action", controller::returnToMenu);
        HBox actions = new HBox(12, playAgainBtn, menuButton);
        actions.setAlignment(Pos.CENTER);
        root.getChildren().addAll(Factory.logo(260), Factory.portrait(winner.getMonster(), 112),
                Factory.label(winner.getName() + " wins!", "hero"),
                Factory.label(winner.getOriginalRole() + "  ·  " + winner.getMonster().type().displayName()
                        + "  ·  Turn " + game.getTurnNumber()
                        + (winner.isConfused() ? "  ·  Playing as " + winner.getRole() : ""), "detail"),
                energyGrid, actions);
        stage.setScene(Factory.scene(root, 1000, 620, false));
    }

    private void addEnergyRow(GridPane grid, int row, String name, String role, String energy, String pos, boolean header) {
        String style = header ? "detail" : "secondary";
        grid.add(Factory.label(name, style), 0, row);
        grid.add(Factory.label(role, style), 1, row);
        grid.add(Factory.label(energy, style), 2, row);
        grid.add(Factory.label(pos, style), 3, row);
    }
}
