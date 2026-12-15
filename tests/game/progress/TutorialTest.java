package game.progress;

import game.engine.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class TutorialTest {
    /** Follows the coach exactly, as the guided match only allows. */
    static List<Tutorial.Lesson> play(Tutorial tutorial, List<Game.Action> learner) {
        Game game = tutorial.game();
        List<Tutorial.Lesson> lessons = new ArrayList<>(tutorial.opening());
        while (game.getWinner() == null && game.getTurnNumber() < 80) {
            Game.Action action = tutorial.expected();
            assertTrue(game.can(action), () -> "coach asked for an illegal " + action);
            assertFalse(tutorial.instruction().isBlank());
            if (game.getCurrent() == game.getPlayer()) learner.add(action);
            lessons.addAll(tutorial.accept(game.submit(game.command(action)).events()));
        }
        return lessons;
    }

    @Test void guidedMatchTeachesEveryTopicByDoingAndEndsInAWin() throws Exception {
        var tutorial = new Tutorial(new Game(Content.load(), Tutorial.setup()));
        List<Game.Action> learner = new ArrayList<>();
        var lessons = play(tutorial, learner);
        Game game = tutorial.game();
        assertSame(game.getPlayer(), game.getWinner(), "the learner wins the practice race");
        assertEquals(EnumSet.allOf(Tutorial.Topic.class), tutorial.taught());
        assertEquals(Tutorial.Topic.values().length, lessons.size(), "each lesson appears once");
        assertEquals(Tutorial.Topic.MOVEMENT, lessons.get(0).topic());
        assertEquals(Tutorial.Topic.WINNING, lessons.get(lessons.size() - 1).topic());
        assertTrue(learner.contains(Game.Action.POWER));
        assertTrue(learner.contains(Game.Action.BRAKE));
        assertTrue(learner.contains(Game.Action.MOVE));
        assertTrue(learner.stream().filter(a -> a == Game.Action.ROLL).count() <= 14, "short enough for a first sitting");
        assertTrue(game.getTurnNumber() <= 30);
        assertEquals("Cragvolt", game.getPlayer().getName());
        assertEquals("Skimfin", game.getOpponent().getName());
    }

    @Test void theScriptIsTheSameEveryTime() throws Exception {
        List<Game.Action> a = new ArrayList<>(), b = new ArrayList<>();
        play(new Tutorial(new Game(Content.load(), Tutorial.setup())), a);
        play(new Tutorial(new Game(Content.load(), Tutorial.setup())), b);
        assertEquals(a, b);
    }

    @Test void everyLessonHasCopy() throws Exception {
        Game game = new Game(Content.load(), Tutorial.setup());
        for (Tutorial.Topic topic : Tutorial.Topic.values()) {
            var lesson = Tutorial.lesson(topic, game);
            assertFalse(lesson.title().isBlank());
            assertTrue(lesson.text().length() > 60, topic.name());
        }
    }
}
