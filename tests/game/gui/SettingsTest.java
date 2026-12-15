package game.gui;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SettingsTest {
    @Test void allPreferencesSurviveRelaunch(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("player/levels.properties");
        var original = new Settings(file);
        original.master = 90;
        original.music = 0;
        original.effects = 48;
        original.muted = true;
        original.reduced = true;
        original.pace = Settings.Pace.EXPRESS;
        original.fullscreen = true;
        original.largeText = true;
        original.tips = false;
        original.tutorial = Settings.Tutorial.SKIPPED;
        original.tutorialLessons = 4;
        original.firstMatchDone = true;
        original.finish();
        var restored = new Settings(file);
        assertEquals(90, restored.master);
        assertEquals(0, restored.music);
        assertEquals(48, restored.effects);
        assertTrue(restored.muted);
        assertTrue(restored.reduced);
        assertEquals(Settings.Pace.EXPRESS, restored.pace);
        assertTrue(restored.fullscreen);
        assertTrue(restored.largeText);
        assertFalse(restored.tips);
        assertEquals(Settings.Tutorial.SKIPPED, restored.tutorial);
        assertEquals(4, restored.tutorialLessons);
        assertTrue(restored.firstMatchDone);
        assertTrue(restored.notice().isEmpty());
        assertTrue(Files.readString(file).contains("version=2"));
    }

    @Test void missingFileGivesFriendlyDefaults(@TempDir Path dir) {
        var settings = new Settings(dir.resolve("none.properties"));
        assertTrue(settings.tips);
        assertFalse(settings.fullscreen || settings.largeText || settings.reduced || settings.muted);
        assertEquals(Settings.Tutorial.NEW, settings.tutorial);
        assertTrue(settings.notice().isEmpty());
    }

    @Test void oneBadEntryNeverResetsTheOthers(@TempDir Path dir) throws Exception {
        var file = dir.resolve("mixed.properties");
        Files.writeString(file, "version=1\nmaster=20\ntutorial=LATER\ntutorialLessons=40\nlargeText=maybe\nreduced=true\n");
        var settings = new Settings(file);
        assertEquals(20, settings.master);
        assertTrue(settings.reduced);
        assertEquals(Settings.Tutorial.NEW, settings.tutorial);
        assertEquals(9, settings.tutorialLessons);
        assertFalse(settings.largeText);
    }

    @Test void unreadableFileIsKeptAsideBeforeDefaultsAreSaved(@TempDir Path dir) throws Exception {
        var file = dir.resolve("broken.properties");
        Files.writeString(file, "master=\\u12G4\n");
        var settings = new Settings(file);
        assertFalse(settings.notice().isEmpty());
        assertEquals(65, settings.master);
        settings.save();
        settings.flush();
        assertEquals("master=\\u12G4\n", Files.readString(dir.resolve("broken.properties.damaged")));
        assertTrue(new Settings(file).notice().isEmpty());
    }

    @Test void newerEntriesAreCarriedForward(@TempDir Path dir) throws Exception {
        var file = dir.resolve("newer.properties");
        Files.writeString(file, "version=9\ncolourTheme=dusk\nmusic=12\n");
        var settings = new Settings(file);
        assertFalse(settings.notice().isEmpty());
        assertEquals(12, settings.music);
        settings.save();
        settings.flush();
        assertTrue(Files.readString(file).contains("colourTheme=dusk"));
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
