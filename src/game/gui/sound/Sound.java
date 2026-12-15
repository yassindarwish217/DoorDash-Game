package game.gui.sound;

import game.gui.Settings;
import javax.sound.sampled.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

import static game.gui.sound.Score.RATE;

/** A single bounded Java Sound stream. The FX thread never opens a mixer or writes samples. */
public final class Sound {
    public enum Cue {
        CLICK(56, 79), DICE(52, 57, 68, 60, 71, 64), STEP(50, 62), STEP_LOW(50, 55),
        DOOR(110, 55, 62, 71), CARD(82, 79, 76, 83), GAIN(84, 72, 79), LOSS(98, 63, 56),
        POWER(85, 57, 64, 69, 76), TURN(110, 67), SHIELD(92, 76, 83), BREAK(64, 78, 66, 54),
        VICTORY(165, 60, 64, 67, 72, 76, 79, 84), DEFEAT(210, 67, 63, 60, 55);
        private final int interval;
        private final int[] notes;

        Cue(int millis, int... notes) {
            interval = RATE * millis / 1000;
            this.notes = notes;
        }
    }

    public static final Sound PLAYER = new Sound(Settings.CURRENT);
    interface Output {
        SourceDataLine open(AudioFormat format) throws LineUnavailableException;
    }

    private final Output device;
    private final Settings settings;
    private final ArrayBlockingQueue<Cue> queue = new ArrayBlockingQueue<>(8);
    private final Score menu = new Score(false);
    private final Score race = new Score(true);
    private final List<Effect> active = new ArrayList<>();
    private volatile boolean playing, inMatch, unavailable, clear;
    private volatile SourceDataLine line;
    private double blend, musicGain, effectsGain;

    Sound(Settings settings) { this(settings, AudioSystem::getSourceDataLine); }

    Sound(Settings settings, Output device) {
        this.settings = settings;
        this.device = device;
    }

    public void start() {
        playing = true;
        Thread thread = new Thread(this::stream, "night-shift-mixer");
        thread.setDaemon(true);
        thread.start();
    }

    public void match(boolean value) { inMatch = value; }
    public boolean unavailable() { return unavailable; }

    public void cue(Cue cue) {
        if (!settings.muted && settings.master > 0 && settings.effects > 0 && !unavailable) queue.offer(cue);
    }

    public void silenceEffects() {
        queue.clear();
        clear = true;
    }

    void stream() {
        AudioFormat format = new AudioFormat(RATE, 16, 1, true, false);
        try (SourceDataLine output = device.open(format)) {
            output.open(format, 2048);
            line = output;
            output.start();
            byte[] block = new byte[512];
            while (playing) {
                mix(block);
                output.write(block, 0, block.length);
            }
            output.stop();
            output.flush();
        } catch (LineUnavailableException | RuntimeException | LinkageError failure) {
            unavailable = true;
            System.err.println("Playing silently. Audio output unavailable: " + failure.getMessage());
        } finally {
            line = null;
            playing = false;
        }
    }

    public void stop() {
        playing = false;
        silenceEffects();
    }

    public boolean running() {
        SourceDataLine current = line;
        return current != null && current.isRunning();
    }

    // Also used for deterministic offline listening tests without an audio device.
    void mix(byte[] block) {
        if (clear || settings.muted) {
            active.clear();
            clear = false;
        }
        Cue cue;
        while ((cue = queue.poll()) != null) {
            if (active.size() == 5) active.remove(0);
            active.add(new Effect(cue));
        }
        double master = settings.muted ? 0 : settings.master / 100.0;
        double music = master * settings.music / 100;
        double effects = master * settings.effects / 100;
        for (int i = 0; i < block.length; i += 2) {
            blend += ((inMatch ? 1 : 0) - blend) * .00035;
            musicGain += (music - musicGain) * .008;
            effectsGain += (effects - effectsGain) * .008;
            double sample = musicGain * (menu.sample() * (1 - blend) + race.sample() * blend);
            for (int j = active.size() - 1; j >= 0; j--) {
                Effect effect = active.get(j);
                sample += effect.sample() * effectsGain;
                if (effect.done()) active.remove(j);
            }
            int pcm = (int) (Math.max(-1, Math.min(1, sample)) * 32767);
            block[i] = (byte) pcm;
            block[i + 1] = (byte) (pcm >> 8);
        }
    }

    private static final class Effect {
        private final Cue cue;
        private int frame;
        private Score.Voice voice;
        private int noise = 173;

        Effect(Cue cue) { this.cue = cue; }

        double sample() {
            if (frame % cue.interval == 0 && frame / cue.interval < cue.notes.length) {
                int index = frame / cue.interval;
                boolean soft = cue == Cue.STEP || cue == Cue.STEP_LOW || cue == Cue.TURN;
                int length = index == cue.notes.length - 1 ? cue.interval * 2 : cue.interval;
                voice = new Score.Voice(cue.notes[index], length, soft ? .10 : .21);
            }
            double sample = voice.sample();
            if (cue == Cue.DICE || cue == Cue.CARD || cue == Cue.BREAK) {
                // A dry, deterministic strike. No game randomness enters the audio stream.
                noise = noise * 1664525 + 1013904223;
                double decay = Math.max(0, 1 - (frame % cue.interval) / (RATE * .032));
                double strike = (noise / (double) Integer.MAX_VALUE) * decay * decay;
                sample = cue == Cue.DICE ? sample * .33 + .125 * strike : sample + .045 * strike;
            }
            frame++;
            return sample;
        }

        boolean done() { return frame >= cue.interval * cue.notes.length && voice.done(); }
    }
}
