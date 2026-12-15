package game.gui.sound;

import game.gui.Settings;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.sound.sampled.LineUnavailableException;
import java.nio.file.Path;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class SoundTest {
    @TempDir Path temp;

    private Settings mix() { return new Settings(temp.resolve("test.properties")); }

    private static byte[] render(Sound sound, int seconds) {
        byte[] data = new byte[Score.RATE * 2 * seconds];
        sound.mix(data);
        return data;
    }

    private static int peak(byte[] data) {
        int peak = 0;
        for (int i = 0; i < data.length; i += 2)
            peak = Math.max(peak, Math.abs((data[i] & 255) | (data[i + 1] << 8)));
        return peak;
    }

    @Test void allCuesResolveAndLeaveSilence() {
        var settings = mix();
        settings.music = 0;
        var sound = new Sound(settings);
        for (var cue : Sound.Cue.values()) {
            sound.cue(cue);
            assertTrue(peak(render(sound, 2)) > 200, cue.toString());
            assertEquals(0, peak(render(sound, 1)), cue.toString());
        }
    }

    @Test void themesDifferAndStayWithinHeadroomForFullPhrases() {
        var settings = mix();
        settings.master = settings.music = 100;
        var menu = new Sound(settings);
        var board = new Sound(settings);
        board.match(true);
        byte[] a = render(menu, 52);
        byte[] b = render(board, 52);
        assertFalse(Arrays.equals(a, b));
        for (byte[] track : new byte[][]{a, b}) {
            assertTrue(peak(track) > 1000);
            assertTrue(peak(track) < 26000);
        }
    }

    @Test void muteAndChannelsAreIndependent() {
        var s = mix();
        var audio = new Sound(s);
        s.master = 0;
        audio.cue(Sound.Cue.POWER);
        assertEquals(0, peak(render(audio, 1)));
        s.master = 100;
        s.effects = 0;
        assertTrue(peak(render(audio, 1)) > 0);
        s.music = 0;
        render(audio, 1); // gain ramp
        audio.cue(Sound.Cue.GAIN);
        assertEquals(0, peak(render(audio, 1)));
        s.effects = 100;
        audio.cue(Sound.Cue.VICTORY);
        audio.mix(new byte[512]);
        s.muted = true;
        assertEquals(0, peak(render(audio, 2)));
        s.muted = false;
        assertEquals(0, peak(render(audio, 1)));
    }

    @Test void missingDeviceDoesNotPreventPlay() {
        Sound silent = new Sound(mix(), format -> { throw new LineUnavailableException("test"); });
        assertDoesNotThrow(silent::stream);
        assertTrue(silent.unavailable());
        assertFalse(silent.running());
        silent.cue(Sound.Cue.DICE);
        silent.stop();
    }
}
