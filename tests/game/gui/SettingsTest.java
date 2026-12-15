package game.gui;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SettingsTest {
    @Test void allPreferencesSurviveRelaunch(@TempDir Path dir) {
        Path file = dir.resolve("player/levels.properties");
        var original = new Settings(file);
        original.master = 90;
        original.music = 0;
        original.effects = 48;
        original.muted = true;
        original.reduced = true;
        original.pace = Settings.Pace.EXPRESS;
        original.finish();
        var restored = new Settings(file);
        assertEquals(90, restored.master);
        assertEquals(0, restored.music);
        assertEquals(48, restored.effects);
        assertTrue(restored.muted);
        assertTrue(restored.reduced);
        assertEquals(Settings.Pace.EXPRESS, restored.pace);
    }

    @Test void invalidPreferencesFallBackOrClamp(@TempDir Path dir) throws Exception {
        var file = dir.resolve("bad.properties");
        Files.writeString(file, "music=wrong\nmaster=101\neffects=-8\nspeed=invalid\n");
        var settings = new Settings(file);
        assertEquals(100, settings.master);
        assertEquals(36, settings.music);
        assertEquals(0, settings.effects);
        assertEquals(Settings.Pace.NORMAL, settings.pace);
    }
}
