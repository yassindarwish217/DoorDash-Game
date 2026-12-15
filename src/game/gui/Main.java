package game.gui;

import game.gui.view.StartView;
import game.gui.factory.Factory;
import game.gui.sound.Sound;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        Sound.PLAYER.start();
        primaryStage.setTitle("Doorway Derby · The night shift");
        primaryStage.getIcons().add(Factory.appIcon());
        primaryStage.setMinWidth(1080);
        primaryStage.setMinHeight(640);
        new StartView(primaryStage);
        primaryStage.setFullScreen(Settings.CURRENT.fullscreen);
        primaryStage.show();
    }

    @Override
    public void stop() {
        Sound.PLAYER.stop();
        game.gui.controller.GameController.flushSaves();
        Settings.CURRENT.finish();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
