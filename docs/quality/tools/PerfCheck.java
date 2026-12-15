package game.gui.controller;

import game.ai.ComputerPlayer;
import game.ai.Difficulty;
import game.engine.*;
import game.engine.monsters.MonsterClass;
import game.gui.Main;
import game.gui.Settings;
import game.gui.view.SetupView;
import game.gui.view.StartView;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.ref.WeakReference;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;

import static game.gui.Settings.CURRENT;

/**
 * Goal 10 desktop profile. Launches the real application in one JVM and measures startup, screen
 * transitions, command-to-settled turn latency, JavaFX pulse pacing during animated turns, heap after
 * garbage collection, threads, scene node counts, and whether closed matches and screens can be
 * collected (weak references) across repeated navigation, rematches and computer matches.
 * Writes perf.json to the output directory. Uses an isolated profile (-Ddoorwayderby.home) and muted sound.
 *
 * Arguments: output directory, then optionally the number of navigation cycles (default 40).
 */
public final class PerfCheck extends Application {
    private Stage stage;
    private final Main app = new Main();
    private final List<Long> pulses = new ArrayList<>();
    private volatile boolean timing;
    private long last;
    private volatile long firstPulseUptime;
    private final Map<String, Object> out = new LinkedHashMap<>();
    private final List<WeakReference<Object>> retired = new ArrayList<>();

    private <T> T fx(java.util.concurrent.Callable<T> action) throws Exception {
        var task = new FutureTask<>(action);
        Platform.runLater(task);
        return task.get(60, TimeUnit.SECONDS);
    }

    private void run(Runnable action) throws Exception { fx(() -> { action.run(); return null; }); }

    private void await(BooleanSupplier condition, int seconds) throws Exception {
        long end = System.nanoTime() + seconds * 1_000_000_000L;
        while (System.nanoTime() < end) {
            if (fx(condition::getAsBoolean)) return;
            Thread.sleep(4);
        }
        throw new AssertionError("Timeout");
    }

    /** Wall time for an action on the JavaFX thread plus the next rendered pulse. */
    private double transition(Runnable action) throws Exception {
        long start = System.nanoTime();
        run(action);
        long pulse = waitPulse();
        return (pulse - start) / 1e6;
    }

    private long waitPulse() throws Exception {
        var seen = new java.util.concurrent.CountDownLatch(1);
        long[] at = new long[1];
        run(() -> new AnimationTimer() {
            @Override public void handle(long now) {
                at[0] = System.nanoTime();
                stop();
                seen.countDown();
            }
        }.start());
        if (!seen.await(10, TimeUnit.SECONDS)) throw new AssertionError("no pulse");
        return at[0];
    }

    private static long heapAfterGc() throws InterruptedException {
        for (int i = 0; i < 4; i++) {
            System.gc();
            Thread.sleep(60);
        }
        return ManagementFactory.getMemoryMXBean().getHeapMemoryUsage().getUsed();
    }

    private int nodes() throws Exception { return fx(() -> stage.getScene().getRoot().lookupAll("*").size()); }

    private long alive() throws InterruptedException {
        heapAfterGc();
        return retired.stream().filter(r -> r.get() != null).count();
    }

    private GameController current() { return GameController.shown; }

    private static Map<String, Object> stats(List<Double> values) {
        var sorted = new ArrayList<>(values);
        Collections.sort(sorted);
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("count", sorted.size());
        if (sorted.isEmpty()) return s;
        s.put("mean", round(sorted.stream().mapToDouble(Double::doubleValue).average().orElse(0)));
        s.put("median", round(sorted.get(sorted.size() / 2)));
        s.put("p95", round(sorted.get(Math.min(sorted.size() - 1, (int) Math.ceil(sorted.size() * .95) - 1))));
        s.put("p99", round(sorted.get(Math.min(sorted.size() - 1, (int) Math.ceil(sorted.size() * .99) - 1))));
        s.put("max", round(sorted.get(sorted.size() - 1)));
        return s;
    }

    private static double round(double v) { return Math.round(v * 100) / 100.0; }

    /** Plays one local match to the end through the controller, one command at a time. */
    private Map<String, Object> playMatch(String label, Settings.Pace pace, boolean reduced) throws Exception {
        var options = new MatchOptions(Role.SCARER, MonsterClass.DASHER, MonsterClass.MULTITASKER, null, false);
        run(() -> {
            CURRENT.pace = pace;
            CURRENT.reduced = reduced;
            GameController.start(stage, options);
        });
        GameController controller = current();
        Game game = fx(controller::game);
        ComputerPlayer brain = ComputerPlayer.create(Difficulty.MEDIUM, 5);
        List<Double> latency = new ArrayList<>(), engine = new ArrayList<>();
        synchronized (pulses) { pulses.clear(); }
        last = 0;
        timing = true;
        int commands = 0;
        while (fx(() -> game.getWinner() == null) && commands < 600) {
            Game.Action action = fx(() -> brain.choose(game));
            Game copy = fx(() -> game.snapshot().restore());
            long e0 = System.nanoTime();
            copy.submit(copy.command(action));
            engine.add((System.nanoTime() - e0) / 1e6);
            long start = System.nanoTime();
            run(() -> {
                switch (action) {
                    case ROLL -> controller.handleRollDice();
                    case MOVE -> controller.handleMove();
                    case BRAKE -> controller.handleBrake();
                    case POWER -> controller.handleUsePowerup();
                    case PLAY_CARD -> controller.handlePlayCard();
                    case TRADE_CARD -> controller.handleTrade();
                }
            });
            await(() -> !controller.resolving() && (game.getWinner() != null || !controller.isComputerTurn()), 30);
            latency.add((System.nanoTime() - start) / 1e6);
            commands++;
        }
        timing = false;
        List<Double> frames = new ArrayList<>();
        synchronized (pulses) { for (long p : pulses) frames.add(p / 1e6); }
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("label", label);
        result.put("pace", pace.name());
        result.put("reducedMotion", reduced);
        result.put("commands", commands);
        result.put("turns", fx(game::getTurnNumber));
        result.put("finished", fx(() -> game.getWinner() != null));
        result.put("engineSubmitMs", stats(engine));
        result.put("commandToSettledMs", stats(latency));
        result.put("pulseIntervalMs", stats(frames));
        long late = frames.stream().filter(f -> f > 1000.0 / 60 * 1.5).count();
        result.put("pulsesOver25ms", late);
        result.put("pulsesOver25msPercent", frames.isEmpty() ? 0 : round(100.0 * late / frames.size()));
        result.put("effectiveFps", frames.isEmpty() ? 0 : round(1000 / (frames.stream().mapToDouble(Double::doubleValue).sum() / frames.size())));
        retired.add(new WeakReference<>(controller));
        System.out.println(label + " " + result);
        return result;
    }

    private void profile(int cycles) throws Exception {
        Map<String, Object> startup = new LinkedHashMap<>();
        startup.put("jvmStartToFirstPulseMs", firstPulseUptime);
        startup.put("heapAfterGcAtHomeMB", round(heapAfterGc() / 1048576.0));
        startup.put("homeSceneNodes", nodes());
        out.put("startup", startup);

        // Repeated navigation: Home -> Setup -> local match (three turns) -> Home.
        List<Double> toSetup = new ArrayList<>(), toMatch = new ArrayList<>(), toHome = new ArrayList<>();
        List<Map<String, Object>> samples = new ArrayList<>();
        var options = new MatchOptions(Role.LAUGHER, MonsterClass.SCHEMER, MonsterClass.DYNAMO, null, false);
        for (int i = 0; i < cycles; i++) {
            Object home = fx(() -> stage.getScene().getRoot());
            retired.add(new WeakReference<>(home));
            toSetup.add(transition(() -> new SetupView(stage, options)));
            retired.add(new WeakReference<>(fx(() -> stage.getScene().getRoot())));
            toMatch.add(transition(() -> GameController.start(stage, options)));
            GameController controller = current();
            for (int t = 0; t < 3; t++) {
                run(controller::handleRollDice);
                run(controller::handleMove);
                await(() -> !controller.resolving(), 20);
            }
            retired.add(new WeakReference<>(controller));
            retired.add(new WeakReference<>(fx(() -> stage.getScene().getRoot())));
            toHome.add(transition(controller::returnToMenu));
            if (i == 0 || (i + 1) % 10 == 0) {
                Map<String, Object> s = new LinkedHashMap<>();
                s.put("cycle", i + 1);
                s.put("heapAfterGcMB", round(heapAfterGc() / 1048576.0));
                s.put("liveThreads", ManagementFactory.getThreadMXBean().getThreadCount());
                s.put("homeSceneNodes", nodes());
                s.put("retiredObjectsStillReachable", alive());
                s.put("retiredObjectsTracked", retired.size());
                samples.add(s);
                System.out.println("navigation " + s);
            }
        }
        Map<String, Object> nav = new LinkedHashMap<>();
        nav.put("cycles", cycles);
        nav.put("homeToSetupMs", stats(toSetup));
        nav.put("setupToMatchMs", stats(toMatch));
        nav.put("matchToHomeMs", stats(toHome));
        nav.put("samples", samples);
        out.put("navigation", nav);

        // Rematches from a live match.
        run(() -> GameController.start(stage, options));
        List<Double> rematch = new ArrayList<>();
        long heapBefore = heapAfterGc();
        for (int i = 0; i < 30; i++) {
            GameController controller = current();
            run(controller::handleRollDice);
            await(() -> !controller.resolving(), 20);
            retired.add(new WeakReference<>(controller));
            rematch.add(transition(controller::restartGame));
        }
        Map<String, Object> rm = new LinkedHashMap<>();
        rm.put("count", 30);
        rm.put("restartMs", stats(rematch));
        rm.put("heapBeforeMB", round(heapBefore / 1048576.0));
        rm.put("heapAfterMB", round(heapAfterGc() / 1048576.0));
        rm.put("retiredObjectsStillReachable", alive());
        out.put("rematches", rm);
        run(() -> current().returnToMenu());

        // Turn latency and pulse pacing during real playback.
        List<Map<String, Object>> matches = new ArrayList<>();
        matches.add(playMatch("normal pace, full motion", Settings.Pace.NORMAL, false));
        matches.add(playMatch("express pace", Settings.Pace.EXPRESS, false));
        matches.add(playMatch("reduced motion", Settings.Pace.NORMAL, true));
        out.put("matches", matches);
        run(() -> current().returnToMenu());

        // A Hard computer thinking on its worker while the JavaFX thread keeps rendering.
        var hard = new MatchOptions(Role.SCARER, MonsterClass.DYNAMO, MonsterClass.DASHER, Difficulty.HARD, true);
        List<Double> probes = new ArrayList<>();
        run(() -> { CURRENT.pace = Settings.Pace.EXPRESS; GameController.start(stage, hard); });
        GameController cpu = current();
        Game cpuGame = fx(cpu::game);
        long end = System.nanoTime() + 8_000_000_000L;
        int cpuCommands = 0, before = fx(cpuGame::getTurnNumber);
        ComputerPlayer brain = ComputerPlayer.create(Difficulty.MEDIUM, 9);
        while (System.nanoTime() < end && fx(() -> cpuGame.getWinner() == null)) {
            if (fx(() -> cpu.isComputerTurn() || cpu.resolving())) {
                long t = System.nanoTime();
                run(() -> { });
                probes.add((System.nanoTime() - t) / 1e6);
                Thread.sleep(10);
                continue;
            }
            Game.Action action = fx(() -> brain.choose(cpuGame));
            run(() -> {
                switch (action) {
                    case ROLL -> cpu.handleRollDice();
                    case MOVE -> cpu.handleMove();
                    case BRAKE -> cpu.handleBrake();
                    case POWER -> cpu.handleUsePowerup();
                    default -> cpu.handleRollDice();
                }
            });
            cpuCommands++;
        }
        Map<String, Object> responsive = new LinkedHashMap<>();
        responsive.put("humanCommands", cpuCommands);
        responsive.put("turnsPlayed", fx(cpuGame::getTurnNumber) - before);
        responsive.put("fxRoundTripWhileComputerActsMs", stats(probes));
        out.put("hardComputerResponsiveness", responsive);
        retired.add(new WeakReference<>(cpu));
        run(() -> current().returnToMenu());
        Thread.sleep(1600);   // any abandoned Hard answer arrives and must be discarded

        Map<String, Object> end2 = new LinkedHashMap<>();
        end2.put("heapAfterGcMB", round(heapAfterGc() / 1048576.0));
        end2.put("liveThreads", ManagementFactory.getThreadMXBean().getThreadCount());
        end2.put("homeSceneNodes", nodes());
        end2.put("retiredObjectsTracked", retired.size());
        end2.put("retiredObjectsStillReachable", alive());
        end2.put("javaVersion", System.getProperty("java.version"));
        end2.put("javafxVersion", System.getProperty("javafx.runtime.version"));
        end2.put("os", System.getProperty("os.name") + " " + System.getProperty("os.version") + " " + System.getProperty("os.arch"));
        end2.put("processors", Runtime.getRuntime().availableProcessors());
        end2.put("maxHeapMB", round(Runtime.getRuntime().maxMemory() / 1048576.0));
        out.put("end", end2);
        System.out.println("end " + end2);
    }

    /** Minimal JSON for maps, lists, strings, numbers and booleans. */
    private static String json(Object value, int depth) {
        String pad = "  ".repeat(depth + 1), close = "  ".repeat(depth);
        if (value instanceof Map<?, ?> map) {
            List<String> parts = new ArrayList<>();
            map.forEach((k, v) -> parts.add(pad + "\"" + k + "\": " + json(v, depth + 1)));
            return parts.isEmpty() ? "{}" : "{\n" + String.join(",\n", parts) + "\n" + close + "}";
        }
        if (value instanceof List<?> list) {
            List<String> parts = new ArrayList<>();
            for (Object v : list) parts.add(pad + json(v, depth + 1));
            return parts.isEmpty() ? "[]" : "[\n" + String.join(",\n", parts) + "\n" + close + "]";
        }
        if (value instanceof Number || value instanceof Boolean) return String.valueOf(value);
        return "\"" + String.valueOf(value).replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    @Override public void start(Stage stage) {
        this.stage = stage;
        File output = new File(getParameters().getRaw().get(0));
        int cycles = getParameters().getRaw().size() > 1 ? Integer.parseInt(getParameters().getRaw().get(1)) : 40;
        output.mkdirs();
        Platform.setImplicitExit(false);
        CURRENT.muted = true;
        CURRENT.tips = false;
        CURRENT.fullscreen = false;
        new AnimationTimer() {
            @Override public void handle(long now) {
                if (firstPulseUptime == 0) firstPulseUptime = ManagementFactory.getRuntimeMXBean().getUptime();
                if (!timing) { last = 0; return; }
                if (last != 0) synchronized (pulses) { pulses.add(now - last); }
                last = now;
            }
        }.start();
        app.start(stage);
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(800);
                profile(cycles);
                Files.writeString(new File(output, "perf.json").toPath(), json(out, 0) + "\n");
                run(() -> { stage.close(); app.stop(); });
                Platform.exit();
            } catch (Throwable failure) {
                failure.printStackTrace();
                System.exit(1);
            }
        }, "perf-driver");
        worker.setDaemon(true);
        worker.start();
    }
}
