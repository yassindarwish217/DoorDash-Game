package game.gui.view;

import game.gui.Settings.Pace;
import game.gui.sound.Sound;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.function.IntConsumer;

import static game.gui.Settings.CURRENT;
import static game.gui.factory.Factory.*;

final class SettingsView {
    private SettingsView() {}

    static void open(Stage stage, Runnable back) {
        var mute = new Button(muteText());
        mute.getStyleClass().add("secondary-action");
        mute.setOnAction(e -> {
            CURRENT.muted = !CURRENT.muted;
            mute.setText(muteText());
            if (!CURRENT.muted) Sound.PLAYER.cue(Sound.Cue.CLICK);
        });
        var speed = new ChoiceBox<Pace>();
        speed.getItems().addAll(Pace.values());
        speed.setValue(CURRENT.pace);
        speed.setAccessibleText("Animation speed");
        speed.setOnAction(e -> CURRENT.pace = speed.getValue());
        var reduced = new CheckBox("Reduced motion");
        reduced.setSelected(CURRENT.reduced);
        speed.disableProperty().bind(reduced.selectedProperty());
        reduced.setOnAction(e -> CURRENT.reduced = reduced.isSelected());
        var done = button("Back", "primary", () -> {
            CURRENT.save();
            back.run();
        });
        done.setCancelButton(true);
        VBox panel = plate(530, label("Sound & motion", "hero"),
                level("Master", CURRENT.master, n -> CURRENT.master = n),
                level("Music", CURRENT.music, n -> CURRENT.music = n),
                level("Effects", CURRENT.effects, n -> CURRENT.effects = n),
                mute, new Separator(), row(16, label("Speed", "detail"), speed, reduced),
                wrapped("Reduced motion shows results immediately. During play, press F to skip the current animation.", "secondary"),
                done);
        if (Sound.PLAYER.unavailable()) panel.getChildren().add(1, label("Audio output unavailable", "turn"));
        show(stage, new StackPane(panel), true);
        done.requestFocus();
    }

    private static String muteText() {
        return CURRENT.muted ? "Unmute sound" : "Mute sound";
    }

    private static HBox level(String name, int initial, IntConsumer setter) {
        Label title = label(name, "detail");
        title.setPrefWidth(72);
        Slider slider = new Slider(0, 100, initial);
        slider.setAccessibleText(name);
        slider.setBlockIncrement(5);
        slider.setPrefWidth(250);
        Label value = label(initial + "%", "name");
        value.setPrefWidth(54);
        value.setAlignment(Pos.CENTER_RIGHT);
        slider.valueProperty().addListener((obs, old, n) -> {
            int percent = (int) Math.round(n.doubleValue());
            setter.accept(percent);
            value.setText(percent + "%");
            if (!slider.isValueChanging()) CURRENT.save();
        });
        slider.valueChangingProperty().addListener((obs, old, dragging) -> {
            if (!dragging) CURRENT.save();
        });
        return row(12, title, slider, value);
    }
}
