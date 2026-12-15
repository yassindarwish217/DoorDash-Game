package game.gui;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/** One application-wide mix. Changes take effect immediately, including during playback. */
public final class Settings {
    public static final Settings CURRENT = new Settings(Path.of(System.getProperty("doordash.settings",
            Path.of(System.getProperty("user.home"), ".doordash", "playback.properties").toString())));
    public enum Pace {
        SLOW(.5), NORMAL(1), FAST(2), EXPRESS(4);
        public final double rate;
        Pace(double rate) { this.rate = rate; }
        @Override public String toString() { return rate == .5 ? "0.5×" : (int) rate + "×"; }
    }
    private final Path path;
    private final java.util.concurrent.ExecutorService writer = Executors.newSingleThreadExecutor(r -> {
        Thread thread = new Thread(r, "save-settings");
        thread.setDaemon(true);
        return thread;
    });
    public volatile int master, music, effects;
    public volatile boolean muted, reduced;
    public volatile Pace pace;

    public Settings(Path path) {
        this.path = path.toAbsolutePath();
        Properties data = new Properties();
        if (Files.isRegularFile(path)) {
            try (var in = Files.newInputStream(path)) {
                data.load(in);
            } catch (IOException | IllegalArgumentException | SecurityException ignored) {
                data.clear();
            }
        }
        master = level(data, "master", 65);
        music = level(data, "music", 36);
        effects = level(data, "effects", 75);
        muted = Boolean.parseBoolean(data.getProperty("mute"));
        reduced = Boolean.parseBoolean(data.getProperty("reduced"));
        try {
            pace = Pace.valueOf(data.getProperty("speed", "NORMAL"));
        } catch (IllegalArgumentException invalid) {
            pace = Pace.NORMAL;
        }
    }

    private static int level(Properties data, String key, int fallback) {
        try {
            return Math.max(0, Math.min(100, Integer.parseInt(data.getProperty(key))));
        } catch (NumberFormatException invalid) {
            return fallback;
        }
    }

    public void save() {
        var data = new Properties();
        data.setProperty("master", Integer.toString(master));
        data.setProperty("music", Integer.toString(music));
        data.setProperty("effects", Integer.toString(effects));
        data.setProperty("mute", Boolean.toString(muted));
        data.setProperty("reduced", Boolean.toString(reduced));
        data.setProperty("speed", pace.name());
        writer.execute(() -> {
            try {
                Files.createDirectories(path.getParent());
                Path temp = path.resolveSibling(path.getFileName() + ".tmp");
                try (var out = Files.newOutputStream(temp)) {
                    data.store(out, "DoorDasH playback");
                }
                Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException | SecurityException error) {
                System.err.println("Could not save playback settings: " + error.getMessage());
            }
        });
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
