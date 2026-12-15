package game.gui;

import game.progress.Storage;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Application-wide preferences: audio, display, animation, accessibility and tutorial progress.
 * Changes take effect immediately, including during playback. The file is versioned; every value is
 * validated and falls back on its own, so one bad entry never resets the rest. A file that cannot be
 * parsed at all is kept as {@code .damaged} before defaults are saved over it, and entries written by
 * a newer version are carried forward unchanged.
 */
public final class Settings {
    public static final int VERSION = 2;
    /** Declared before CURRENT: static fields initialise in order, and CURRENT reads this set. */
    private static final Set<String> KNOWN = Set.of("version", "master", "music", "effects", "mute", "reduced",
            "speed", "fullscreen", "largeText", "tips", "tutorial", "tutorialLessons", "firstMatchDone");

    public static final Settings CURRENT = new Settings(Path.of(System.getProperty("doorwayderby.settings",
            Storage.home().resolve("playback.properties").toString())));

    public enum Pace {
        SLOW(.5), NORMAL(1), FAST(2), EXPRESS(4);
        public final double rate;
        Pace(double rate) { this.rate = rate; }
        @Override public String toString() { return rate == .5 ? "0.5×" : (int) rate + "×"; }
    }

    /** Guided match progress, separate from competitive statistics. */
    public enum Tutorial { NEW, STARTED, SKIPPED, DONE }

    private final Path path;
    private final java.util.concurrent.ExecutorService writer = Executors.newSingleThreadExecutor(r -> {
        Thread thread = new Thread(r, "save-settings");
        thread.setDaemon(true);
        return thread;
    });
    private final Properties carried = new Properties();
    private volatile boolean damaged;
    public volatile int master, music, effects;
    public volatile boolean muted, reduced;
    public volatile Pace pace;
    /** Display: open in fullscreen; larger type throughout. */
    public volatile boolean fullscreen, largeText;
    /** Contextual first-match tips and hints. */
    public volatile boolean tips;
    public volatile Tutorial tutorial;
    /** Lessons the guided match has shown, at most nine. */
    public volatile int tutorialLessons;
    /** A full match was finished at least once, so first-match guidance can step back. */
    public volatile boolean firstMatchDone;
    private volatile String notice = "";

    public Settings(Path path) {
        this.path = path.toAbsolutePath();
        Properties data = new Properties();
        if (Files.isRegularFile(path)) {
            try (Reader in = Files.newBufferedReader(path, StandardCharsets.ISO_8859_1)) {
                data.load(in);
            } catch (IOException | IllegalArgumentException | SecurityException unreadable) {
                data.clear();
                damaged = true;
                notice = "Preferences could not be read and were reset. The old file is kept as "
                        + path.getFileName() + ".damaged.";
            }
        }
        int version = level(data, "version", 1, Integer.MAX_VALUE, 1);
        if (version > VERSION) notice = "Preferences come from a newer Doorway Derby; unknown entries are kept.";
        for (String key : data.stringPropertyNames()) if (!KNOWN.contains(key)) carried.setProperty(key, data.getProperty(key));
        master = level(data, "master", 0, 100, 65);
        music = level(data, "music", 0, 100, 36);
        effects = level(data, "effects", 0, 100, 75);
        muted = flag(data, "mute", false);
        reduced = flag(data, "reduced", false);
        pace = choice(Pace.class, data.getProperty("speed"), Pace.NORMAL);
        fullscreen = flag(data, "fullscreen", false);
        largeText = flag(data, "largeText", false);
        tips = flag(data, "tips", true);
        tutorial = choice(Tutorial.class, data.getProperty("tutorial"), Tutorial.NEW);
        tutorialLessons = level(data, "tutorialLessons", 0, 9, 0);
        firstMatchDone = flag(data, "firstMatchDone", false);
    }

    /** A sentence when the file was damaged or newer, else empty. */
    public String notice() { return notice; }

    private static int level(Properties data, String key, int min, int max, int fallback) {
        try {
            return Math.max(min, Math.min(max, Integer.parseInt(data.getProperty(key).strip())));
        } catch (NumberFormatException | NullPointerException invalid) {
            return fallback;
        }
    }

    private static boolean flag(Properties data, String key, boolean fallback) {
        String value = data.getProperty(key);
        if ("true".equalsIgnoreCase(value == null ? null : value.strip())) return true;
        if ("false".equalsIgnoreCase(value == null ? null : value.strip())) return false;
        return fallback;
    }

    private static <E extends Enum<E>> E choice(Class<E> type, String value, E fallback) {
        try {
            return Enum.valueOf(type, value.strip());
        } catch (IllegalArgumentException | NullPointerException invalid) {
            return fallback;
        }
    }

    public void save() {
        var data = new Properties();
        data.putAll(carried);
        data.setProperty("version", Integer.toString(VERSION));
        data.setProperty("master", Integer.toString(master));
        data.setProperty("music", Integer.toString(music));
        data.setProperty("effects", Integer.toString(effects));
        data.setProperty("mute", Boolean.toString(muted));
        data.setProperty("reduced", Boolean.toString(reduced));
        data.setProperty("speed", pace.name());
        data.setProperty("fullscreen", Boolean.toString(fullscreen));
        data.setProperty("largeText", Boolean.toString(largeText));
        data.setProperty("tips", Boolean.toString(tips));
        data.setProperty("tutorial", tutorial.name());
        data.setProperty("tutorialLessons", Integer.toString(tutorialLessons));
        data.setProperty("firstMatchDone", Boolean.toString(firstMatchDone));
        writer.execute(() -> {
            try {
                Files.createDirectories(path.getParent());
                if (damaged && Files.exists(path)) {
                    Files.move(path, path.resolveSibling(path.getFileName() + ".damaged"), StandardCopyOption.REPLACE_EXISTING);
                    damaged = false;
                }
                Path temp = path.resolveSibling(path.getFileName() + ".tmp");
                try (var out = Files.newOutputStream(temp)) {
                    data.store(out, "Doorway Derby preferences");
                }
                Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException | SecurityException error) {
                System.err.println("Could not save preferences: " + error.getMessage());
            }
        });
    }

    /** Waits for queued writes; tests and shutdown use it. */
    public void flush() {
        var done = new java.util.concurrent.CompletableFuture<Void>();
        writer.execute(() -> done.complete(null));
        try {
            done.get(2, TimeUnit.SECONDS);
        } catch (Exception interrupted) {
            if (interrupted instanceof InterruptedException) Thread.currentThread().interrupt();
        }
    }

    public void finish() {
        save();
        writer.shutdown();
        try {
            writer.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        }
    }
}
