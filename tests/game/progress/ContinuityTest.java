package game.progress;

import game.ai.Budget;
import game.ai.ComputerPlayer;
import game.ai.Difficulty;
import game.engine.*;
import game.engine.monsters.MonsterClass;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Save and restore must not change a match. Each case plays a full match uninterrupted, then plays it
 * again, saves to a real file at a chosen moment (often in the middle of an effect), loads the file
 * into a fresh game and a fresh computer, finishes, and compares the complete event trace and the
 * final state with the uninterrupted run.
 */
class ContinuityTest {
    static Content content;

    @BeforeAll static void load() throws Exception { content = Content.load(); }

    /** The seat under test is driven by a computer whose decision stream is saved and restored. */
    record Plan(Rules rules, Difficulty cpu, long seed, String moment) {}

    static final Map<String, BiPredicate<Map<String, String>, List<GameEvent>>> MOMENTS = new LinkedHashMap<>();
    static void moment(String name, Predicate<Map<String, String>> test) { MOMENTS.put(name, (s, e) -> test.test(s)); }
    static {
        MOMENTS.put("opening", (s, e) -> true);
        moment("move-or-brake pending", s -> !s.get("choice").equals("none"));
        moment("confusion running", s -> !s.get("player.confusion").equals("0") || !s.get("opponent.confusion").equals("0"));
        moment("boost running", s -> !s.get("player.speed").equals("0") || !s.get("opponent.speed").equals("0"));
        moment("frozen", s -> s.get("player.frozen").equals("true") || s.get("opponent.frozen").equals("true"));
        moment("shielded", s -> s.get("player.shielded").equals("true") || s.get("opponent.shielded").equals("true"));
        moment("card held", s -> !s.get("player.held").equals("none") || !s.get("opponent.held").equals("none"));
        moment("pre-roll action used", s -> s.get("powerUsed").equals("true") || s.get("cardUsed").equals("true"));
        moment("a third of the deck drawn", s -> s.get("discards").split(",").length >= 8);
        MOMENTS.put("deck refilled", (s, e) -> e.stream().anyMatch(x -> x.kind() == GameEvent.Kind.RESHUFFLE));
        moment("late race", s -> Integer.parseInt(s.get("turn")) >= 40);
    }

    static Stream<Arguments> plans() {
        List<Arguments> plans = new ArrayList<>();
        long seed = 11;
        for (Rules rules : List.of(Rules.CLASSIC, Rules.STRATEGY, Rules.QUICK))
            for (Difficulty level : List.of(Difficulty.EASY, Difficulty.MEDIUM, Difficulty.HARD))
                for (String moment : MOMENTS.keySet())
                    if ((rules.holdsCards() || !moment.equals("card held")) && !moment.equals("deck refilled"))
                        plans.add(Arguments.of(new Plan(rules, level, seed++ * 7919, moment)));
        // A refill needs 24 draws, which the tuned modes rarely reach; the long Original race does.
        for (Difficulty level : Difficulty.values())
            plans.add(Arguments.of(new Plan(Rules.ORIGINAL, level, seed++ * 7919, "deck refilled")));
        return plans.stream();
    }

    /** A recorded match: every accepted action, the events of each, the states before each. */
    static final class Run {
        final Game game;
        final ComputerPlayer cpu;
        final long cpuSeed;
        final List<Game.Action> actions = new ArrayList<>();
        final List<GameEvent> events = new ArrayList<>();
        int decisions;

        Run(Game game, ComputerPlayer cpu, long cpuSeed) {
            this.game = game;
            this.cpu = cpu;
            this.cpuSeed = cpuSeed;
        }

        /** The second seat is the saved computer; the first is a stateless stand-in for a human. */
        Game.Action next() {
            if (game.getCurrent() == game.getOpponent()) {
                decisions++;
                return cpu.choose(game);
            }
            long human = game.getSeed() * 31 + actions.size();
            return ComputerPlayer.create(Difficulty.MEDIUM, human, Budget.STANDARD).choose(game);
        }

        void step() {
            Game.Action action = next();
            Game.Result result = game.submit(game.command(action));
            assertTrue(result.accepted(), () -> "Refused " + action + " " + result.rejection());
            actions.add(action);
            events.addAll(result.events());
        }

        boolean done() { return game.getWinner() != null || game.getTurnNumber() > 400; }
    }

    static Budget budget(Difficulty level) {
        return level == Difficulty.HARD ? new Budget(16, 24, 0) : Budget.STANDARD;
    }

    static Run start(Plan plan) {
        var setup = new Game.Setup(Role.SCARER, plan.seed(), plan.rules(), null, null);
        long cpuSeed = plan.seed() ^ 0x5DEECE66DL;
        return new Run(new Game(content, setup), ComputerPlayer.create(plan.cpu(), cpuSeed, budget(plan.cpu())), cpuSeed);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("plans")
    void restoredMatchFollowsTheUninterruptedTrace(Plan requested, @TempDir Path dir) {
        var moment = MOMENTS.get(requested.moment());
        Plan plan = requested;
        Run straight = null;
        int savePoint = -1;
        // Some moments are rare; walk to the next seed until the uninterrupted match reaches it.
        for (int attempt = 0; savePoint < 0 && attempt < 200; attempt++) {
            plan = new Plan(requested.rules(), requested.cpu(), requested.seed() + attempt, requested.moment());
            straight = start(plan);
            while (!straight.done()) {
                if (savePoint < 0 && moment.test(straight.game.state(), straight.events)) savePoint = straight.actions.size();
                straight.step();
            }
            // The Original race may lap for hundreds of turns; both runs then stop at the same cap.
            if (plan.rules() != Rules.ORIGINAL) assertNotNull(straight.game.getWinner(), "uninterrupted match must finish");
        }
        assertTrue(savePoint >= 0, "no seed reached " + requested.moment());

        Run first = start(plan);
        while (first.actions.size() < savePoint) first.step();
        Map<String, String> before = first.game.state();
        assertTrue(moment.test(before, first.events));
        var saved = new SavedMatch("match-" + plan.seed(), 1L,
                new Game.Setup(Role.SCARER, plan.seed(), plan.rules(), null, null), Role.SCARER, null, null,
                plan.cpu().name(), false, "", "", first.cpuSeed, first.decisions, 1234, first.actions, before);
        Path file = dir.resolve("match.save");
        assertDoesNotThrow(() -> saved.save(file));

        SavedMatch.Slot slot = SavedMatch.load(file);
        assertTrue(slot.available(), slot.message());
        SavedMatch loaded = slot.match();
        assertEquals(saved, loaded);
        SavedMatch.Restored restored = loaded.restore(content);
        assertEquals(before, restored.game().state());
        ComputerPlayer cpu = ComputerPlayer.create(Difficulty.valueOf(loaded.difficulty()), loaded.computerSeed(),
                budget(plan.cpu()));
        cpu.skip(loaded.computerDecisions());
        Run resumed = new Run(restored.game(), cpu, loaded.computerSeed());
        resumed.actions.addAll(loaded.actions());
        resumed.events.addAll(restored.events());
        resumed.decisions = loaded.computerDecisions();
        while (!resumed.done()) resumed.step();

        assertTrue(savePoint < straight.actions.size(), "saved before the end");
        System.out.printf("continuity %s %s %s seed %d: saved after %d of %d actions, %d events, %d computer decisions%n",
                plan.rules().name(), plan.cpu(), plan.moment(), plan.seed(), savePoint, straight.actions.size(),
                straight.events.size(), loaded.computerDecisions());
        assertEquals(straight.events, resumed.events, "event trace");
        assertEquals(straight.actions, resumed.actions, "actions");
        assertEquals(straight.game.state(), resumed.game.state(), "final state");
        assertEquals(straight.game.getWinner() == null ? null : straight.game.getWinner().getName(),
                resumed.game.getWinner() == null ? null : resumed.game.getWinner().getName());
    }

    @Test void resumedCommandsCannotRepeatAnAction() throws Exception {
        Plan plan = new Plan(Rules.CLASSIC, Difficulty.EASY, 404, "opening");
        Run run = start(plan);
        for (int i = 0; i < 12; i++) run.step();
        Game.Command stale = run.game.command(Game.Action.ROLL);
        var saved = new SavedMatch("dup", 1, new Game.Setup(Role.SCARER, 404, Rules.CLASSIC, null, null), Role.SCARER,
                null, null, "EASY", false, "", "", run.cpuSeed, run.decisions, 0, run.actions, run.game.state());
        Game restored = saved.restore(content).game();
        assertEquals(Game.Rejection.WRONG_ACTOR, restored.rejection(stale), "a command from before the reload is refused");
        Game.Command fresh = restored.command(Game.Action.ROLL);
        assertTrue(restored.submit(fresh).accepted());
        assertNotNull(restored.rejection(fresh), "the same command twice is refused");
    }

    @Test void editedOrChangedSavesAreRefusedNotResumed(@TempDir Path dir) throws Exception {
        Plan plan = new Plan(Rules.STRATEGY, Difficulty.MEDIUM, 909, "opening");
        Run run = start(plan);
        for (int i = 0; i < 20; i++) run.step();
        var saved = new SavedMatch("edit", 1, new Game.Setup(Role.SCARER, 909, Rules.STRATEGY, null, null), Role.SCARER,
                null, null, "MEDIUM", false, "", "", run.cpuSeed, run.decisions, 0, run.actions, run.game.state());
        var richer = new LinkedHashMap<>(saved.state());
        richer.put("player.energy", "9999");
        var forged = new SavedMatch("edit", 1, saved.setup(), Role.SCARER, null, null, "MEDIUM", false, "", "",
                run.cpuSeed, run.decisions, 0, run.actions, richer);
        var error = assertThrows(IllegalStateException.class, () -> forged.restore(content));
        assertTrue(error.getMessage().contains("player.energy"), error.getMessage());
        assertThrows(IllegalStateException.class, () -> saved.restore(content.mirroredRoster()));
        var extra = new ArrayList<>(saved.actions());
        extra.add(Game.Action.MOVE);
        var illegal = new SavedMatch("edit", 1, saved.setup(), Role.SCARER, null, null, "MEDIUM", false, "", "",
                run.cpuSeed, run.decisions, 0, extra, saved.state());
        if (saved.restore(content).game().getChoice() == null)
            assertThrows(IllegalStateException.class, () -> illegal.restore(content));

        Path file = dir.resolve("match.save");
        saved.save(file);
        String text = Files.readString(file).replace("state.player.energy=", "state.player.energy=1");
        Files.writeString(file, text);
        var slot = SavedMatch.load(file);
        assertFalse(slot.available());
        assertEquals(Storage.Status.DAMAGED, slot.status());
        assertTrue(Files.exists(file), "a refused save is never deleted");
    }

    @Test void savedFieldsCoverEveryRequiredPartOfTheMatch() throws Exception {
        var game = new Game(content, new Game.Setup(Role.LAUGHER, 5, Rules.STRATEGY, MonsterClass.SCHEMER, MonsterClass.DASHER));
        Set<String> keys = game.state().keySet();
        for (String key : List.of("rules", "seed", "turn", "current", "lastDie", "powerUsed", "cardUsed", "choice",
                "player.class", "player.team", "player.energy", "player.position", "player.frozen", "player.shielded",
                "player.confusion", "player.speed", "player.held", "opponent.held", "stations", "doors", "deck",
                "discards", "random.dice", "random.deck"))
            assertTrue(keys.contains(key), key);
    }
}
