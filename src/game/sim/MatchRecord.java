package game.sim;

import game.engine.Role;
import game.engine.monsters.MonsterClass;

import java.util.List;

/**
 * Outcome of one headless match. Seat 1 moves first. An unfinished match has winnerSeat 0 and
 * turns equal to the cap; it is never counted as a win for anyone. A match stopped by an anomaly
 * also has winnerSeat 0, turns equal to the last turn played, and is excluded from reports.
 *
 * @param turns       individual turn on which the match was won, or the cap when unfinished
 * @param energyAt    energy of seats 1 and 2 when each checkpoint turn began, or -1 if already over
 * @param anomaly     first invariant violation, or empty
 */
public record MatchRecord(int id, long seed, int pair, String design, Seat first, Seat second,
                          int winnerSeat, int turns, int[][] energyAt, List<CardUse> cards, String anomaly,
                          int focusSeat) {

    /** Marks which seat played the experiment's focus strategy in a versus run. */
    public MatchRecord withFocus(int seat) {
        return new MatchRecord(id, seed, pair, design, first, second, winnerSeat, turns, energyAt, cards, anomaly, seat);
    }

    /** Turns at which both balances are sampled for the energy progression report. */
    public static final int[] CHECKPOINTS = {10, 20, 30, 40, 50, 60, 80, 100, 125, 150};

    public boolean finished() { return winnerSeat != 0; }
    public boolean finishedWithin(int limit) { return finished() && turns <= limit; }
    public Seat seat(int number) { return number == 1 ? first : second; }
    public Seat winner() { return finished() ? seat(winnerSeat) : null; }
    public Seat scarer() { return first.team() == Role.SCARER ? first : second; }
    public Seat laugher() { return first.team() == Role.LAUGHER ? first : second; }
    public boolean mirror() { return first.type() == second.type(); }

    /** Per-seat totals. Gains are door rewards after class bonuses; losses are doors and socks. */
    public record Seat(String monster, MonsterClass type, Role team, int startEnergy, int endEnergy,
                       int endPosition, int powers, int allyPowers, int draws, int gained, int lost,
                       int paid, int stolenIn, int stolenOut, int doorsGained, int doorsLost,
                       int finishVisits, int laps, int blocked, int skips, int boostedMoves,
                       int recharged, int recharges, int choices, int brakes) {}

    /** Immediate effect of a drawn card: drawer change minus opponent change. */
    public record CardUse(String card, int seat, int energySwing, int positionSwing) {}
}
