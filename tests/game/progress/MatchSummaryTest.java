package game.progress;

import game.ai.ComputerPlayer;
import game.ai.Difficulty;
import game.engine.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static game.engine.GameEvent.Kind.*;
import static org.junit.jupiter.api.Assertions.*;

/** Goal 10: statistics come from engine events, so check them against a complete played match. */
class MatchSummaryTest {
    @ParameterizedTest
    @ValueSource(strings = {"CLASSIC", "STRATEGY", "QUICK"})
    void summaryAgreesWithTheEventLedger(String mode) throws Exception {
        Game game = new Game(Content.load(), new Game.Setup(Role.LAUGHER, 4242, Rules.named(mode)));
        ComputerPlayer a = ComputerPlayer.create(Difficulty.MEDIUM, 1), b = ComputerPlayer.create(Difficulty.EASY, 2);
        List<GameEvent> events = new ArrayList<>();
        while (game.getWinner() == null) {
            var cpu = game.getCurrent() == game.getPlayer() ? a : b;
            Game.Result result = game.submit(game.command(cpu.choose(game)));
            assertTrue(result.accepted());
            events.addAll(result.events());
        }
        for (Player seat : List.of(game.getPlayer(), game.getOpponent())) {
            var s = MatchSummary.of("id-" + mode, 5L, game, events, seat, seat == game.getPlayer() ? null : "EASY", 1234);
            String me = seat.getName();
            assertEquals(game.getWinner() == seat, s.won());
            assertEquals(game.getTurnNumber(), s.turns());
            assertEquals(seat.getEnergy(), s.finalEnergy());
            assertTrue(s.peakEnergy() >= s.finalEnergy());
            assertEquals(count(events, DOOR, me), s.doors());
            assertEquals(count(events, POWER, me), s.powers());
            assertEquals(count(events, BLOCK, me), s.blocks());
            assertEquals(count(events, DRAW, me) + count(events, PLAY, me) + count(events, TRADE, me)
                    - count(events, HOLD, me), s.cardsUsed());
            assertTrue(s.maxDeficit() >= 0 && s.maxDeficit() < Constants.BOARD_SIZE);
            assertEquals(mode, s.mode());
            assertEquals(seat == game.getPlayer() ? "LOCAL" : "EASY", s.opponent());
            assertEquals(seat != game.getPlayer(), s.againstComputer());
            assertEquals(s, MatchSummary.decode(s.encode()), "history lines round-trip");
        }
    }

    @Test void titlesAndDamagedHistoryLines() {
        var s = ProfileTest.match("x", true, "QUICK", "HARD", "Skimfin", "DASHER", "LAUGHER", 30);
        assertEquals("Quick Match", s.modeTitle());
        assertEquals("Hard computer", s.opponentTitle());
        assertEquals("Local rival", ProfileTest.match("y", false, "MYSTERY", "LOCAL", "a", "DASHER", "SCARER", 3).opponentTitle());
        assertEquals("MYSTERY", ProfileTest.match("y", false, "MYSTERY", "LOCAL", "a", "DASHER", "SCARER", 3).modeTitle());
        assertThrows(IllegalArgumentException.class, () -> MatchSummary.decode("a|b|c"));
        String line = s.encode();
        assertThrows(NumberFormatException.class, () -> MatchSummary.decode(line.replace("|30|", "|thirty|")));
    }

    private static long count(List<GameEvent> events, GameEvent.Kind kind, String subject) {
        return events.stream().filter(e -> e.kind() == kind && e.subject().equals(subject)).count();
    }
}
