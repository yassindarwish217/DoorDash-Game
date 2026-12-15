package game.gui.sound;

import java.util.ArrayList;
import java.util.List;

/** Original two-voice night shift score. Each bar has eight subdivisions, zero means rest. */
final class Score {
    static final int RATE = 22050;
    private static final int[][] MENU = {
            {64,0,0,67,0,71,0,0}, {69,0,0,0,0,64,62,0},
            {60,0,64,0,0,0,67,0}, {62,0,0,0,0,0,0,0},
            {64,0,0,67,0,72,0,0}, {71,0,69,0,0,0,64,0},
            {67,0,0,62,0,0,59,0}, {60,0,0,0,0,0,0,0}
    };
    private static final int[][] RACE = {
            {69,0,72,0,0,76,0,0}, {0,74,0,72,0,0,67,0},
            {65,0,0,69,0,72,0,0}, {67,0,0,0,0,0,0,0},
            {0,64,0,67,69,0,0,72}, {0,0,71,0,0,67,0,0},
            {65,0,69,0,0,0,67,0}, {64,0,0,0,0,0,0,0}
    };
    private static final int[] BASS = {45, 43, 41, 43, 45, 40, 41, 36};
    private final List<Voice> voices = new ArrayList<>();
    private final int step;
    private final boolean race;
    private int tick;
    private int frames;

    Score(boolean race) {
        this.race = race;
        step = (int) (RATE * (race ? .286 : .39));
    }

    private void beat() {
        int bar = tick / 8, slot = tick % 8;
        int root = BASS[bar % 8];
        if (slot == 0) voices.add(new Voice(root, step * 6, .15));
        if (slot == 4 && (race || bar % 2 == 0)) voices.add(new Voice(root + 7, step * 3, .074));
        int note = (race ? RACE : MENU)[bar % 8][slot];
        // Leave space for play. The second phrase drops to a lower register and answers the bass.
        if (note != 0 && (bar < 8 || slot < 5))
            voices.add(new Voice(note - (bar >= 8 ? 12 : 0), step * 3, .086));
        if (bar >= 8 && slot == 6) voices.add(new Voice(root + 19, step * 2, .058));
        tick = (tick + 1) % 128;
    }

    double sample() {
        if (frames++ % step == 0) beat();
        double value = 0;
        for (int i = voices.size() - 1; i >= 0; i--) {
            Voice voice = voices.get(i);
            value += voice.sample();
            if (voice.done()) voices.remove(i);
        }
        return value;
    }

    /** Soft mallet with a short attack, rounded tail and a quiet second partial. */
    static final class Voice {
        private final double frequency, level;
        private final int duration;
        private int frame;

        Voice(int midi, int length, double level) {
            frequency = 2 * Math.PI * 440 * Math.pow(2, (midi - 69) / 12.0) / RATE;
            duration = length;
            this.level = level;
        }

        double sample() {
            double phase = frequency * frame;
            double tail = 1 - frame / (double) duration;
            double attack = Math.min(1, frame++ / 120.0);
            return level * attack * tail * tail * (Math.sin(phase) + .18 * Math.sin(phase * 2.003));
        }

        boolean done() { return frame >= duration; }
    }
}
