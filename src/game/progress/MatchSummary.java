package game.progress;

import game.engine.Game;
import game.engine.GameEvent;
import game.engine.Player;

import java.util.List;
import java.util.Map;

import static game.engine.GameEvent.Kind.*;

/**
 * One finished match from the first seat's point of view ("You" against the computer, Player 1 in
 * local play). Built only from engine events and the final state, never from the screen.
 *
 * @param opponent    the computer difficulty name, or {@code LOCAL}
 * @param powers      powers this seat used, bought or granted by an allied station
 * @param cardsUsed   cards that took effect for this seat: resolved draws, plays and trades
 * @param maxDeficit  the most cells this seat ever trailed the rival by
 * @param swapAhead   a swap card moved this seat ahead
 */
public record MatchSummary(String id, long finishedAt, String mode, String opponent,
                           String monster, String monsterClass, String team, String rivalMonster,
                           boolean won, int turns, long millis, int peakEnergy, int finalEnergy,
                           int powers, int cardsUsed, int doors, int blocks, int maxDeficit,
                           boolean swapAhead, int rivalPosition, boolean rivalFrozen) {

    public boolean againstComputer() { return !opponent.equals("LOCAL"); }

    public static MatchSummary of(String id, long finishedAt, Game game, List<GameEvent> events,
                                  Player you, String difficulty, long millis) {
        Player rival = you == game.getPlayer() ? game.getOpponent() : game.getPlayer();
        String me = you.getName();
        int peak = you.getEnergy(), powers = 0, cards = 0, doors = 0, blocks = 0, deficit = 0;
        int mine = 0, theirs = 0;
        boolean swapAhead = false;
        for (GameEvent e : events) {
            boolean self = e.subject().equals(me);
            switch (e.kind()) {
                case REWARD, RECHARGE, LOSS, PAYMENT, TRANSFER -> {
                    if (self) peak = Math.max(peak, Math.max(e.before(), e.after()));
                }
                case POWER -> { if (self) powers++; }
                case DRAW, PLAY, TRADE -> { if (self) cards++; }
                case HOLD -> { if (self) cards--; }
                case DOOR -> { if (self) doors++; }
                case BLOCK -> { if (self) blocks++; }
                default -> { }
            }
            if (e.kind() == MOVE || e.kind() == TRANSPORT || e.kind() == SWAP || e.kind() == RESET) {
                if (self) {
                    if (e.kind() == SWAP && e.after() > e.before()) swapAhead = true;
                    mine = e.after();
                } else if (e.subject().equals(rival.getName())) {
                    theirs = e.after();
                }
                deficit = Math.max(deficit, theirs - mine);
            }
        }
        return new MatchSummary(id, finishedAt, game.getRules().name(), difficulty == null ? "LOCAL" : difficulty,
                me, you.getMonster().type().name(), you.getOriginalRole().name(), rival.getName(),
                game.getWinner() == you, game.getTurnNumber(), millis, peak, you.getEnergy(), powers, cards,
                doors, blocks, deficit, swapAhead, rival.getPosition(), rival.isFrozen());
    }

    /** One history line, '|' separated; names come from the roster CSV and never contain '|'. */
    String encode() {
        return String.join("|", id, Long.toString(finishedAt), mode, opponent, monster, monsterClass, team,
                rivalMonster, Boolean.toString(won), Integer.toString(turns), Long.toString(millis),
                Integer.toString(peakEnergy), Integer.toString(finalEnergy), Integer.toString(powers),
                Integer.toString(cardsUsed), Integer.toString(doors), Integer.toString(blocks),
                Integer.toString(maxDeficit), Boolean.toString(swapAhead), Integer.toString(rivalPosition),
                Boolean.toString(rivalFrozen));
    }

    static MatchSummary decode(String line) {
        String[] f = line.split("\\|", -1);
        if (f.length != 21) throw new IllegalArgumentException("history entry has " + f.length + " fields");
        return new MatchSummary(f[0], Long.parseLong(f[1]), f[2], f[3], f[4], f[5], f[6], f[7],
                Boolean.parseBoolean(f[8]), Integer.parseInt(f[9]), Long.parseLong(f[10]), Integer.parseInt(f[11]),
                Integer.parseInt(f[12]), Integer.parseInt(f[13]), Integer.parseInt(f[14]), Integer.parseInt(f[15]),
                Integer.parseInt(f[16]), Integer.parseInt(f[17]), Boolean.parseBoolean(f[18]),
                Integer.parseInt(f[19]), Boolean.parseBoolean(f[20]));
    }

    static final Map<String, String> MODE_TITLES = Map.of("CLASSIC", "Classic", "STRATEGY", "Strategy",
            "QUICK", "Quick Match", "ORIGINAL", "Original");

    public String modeTitle() { return MODE_TITLES.getOrDefault(mode, mode); }

    public String opponentTitle() {
        return againstComputer() ? opponent.charAt(0) + opponent.substring(1).toLowerCase() + " computer" : "Local rival";
    }
}
