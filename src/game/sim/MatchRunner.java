package game.sim;

import game.engine.*;
import game.engine.monsters.MonsterClass;

import java.util.*;

import static game.engine.GameEvent.Kind.*;

/**
 * Plays one match through the public engine API and audits every accepted result. The runner keeps
 * its own ledger of balances and positions rebuilt only from events, then compares it with the live
 * state after each command. Any disagreement, illegal choice or broken invariant ends the match as
 * an anomaly. The runner never decides a winner: only Game.getWinner does.
 */
public final class MatchRunner {
    private final Content content;
    private final int maxTurns;

    public MatchRunner(Content content, int maxTurns) {
        if (maxTurns < 1) throw new IllegalArgumentException("maxTurns must be positive");
        this.content = content;
        this.maxTurns = maxTurns;
    }

    public MatchRecord run(int id, int pair, String design, Game.Setup setup, Strategy first, Strategy second) {
        Game game = new Game(content, setup);
        Player[] seats = {game.getPlayer(), game.getOpponent()};
        Strategy[] strategies = {first.forMatch(setup.seed(), 1), second.forMatch(setup.seed(), 2)};
        Tally[] tallies = {new Tally(seats[0]), new Tally(seats[1])};
        Map<String, Integer> energy = new HashMap<>();
        Map<String, Integer> position = new HashMap<>();
        List<Player> everyone = new ArrayList<>(game.getBoard().getStationedMonsters());
        everyone.addAll(List.of(seats));
        for (Player p : everyone) {
            energy.put(p.getName(), p.getEnergy());
            position.put(p.getName(), p.getPosition());
        }
        int[][] energyAt = new int[MatchRecord.CHECKPOINTS.length][];
        List<MatchRecord.CardUse> cards = new ArrayList<>();
        String anomaly = "";
        int checkpoint = 0;

        while (game.getWinner() == null && game.getTurnNumber() <= maxTurns && anomaly.isEmpty()) {
            int turn = game.getTurnNumber();
            while (checkpoint < energyAt.length && MatchRecord.CHECKPOINTS[checkpoint] <= turn) {
                energyAt[checkpoint++] = new int[]{seats[0].getEnergy(), seats[1].getEnergy()};
            }
            Player actor = game.getCurrent();
            int seat = actor == seats[0] ? 0 : 1;
            Game.Action action = strategies[seat].choose(game);
            Game.Choice offered = game.getChoice();
            Game.Result result = game.submit(game.command(action));
            if (!result.accepted()) {
                anomaly = "Strategy " + strategies[seat].name() + " chose rejected " + action + ": " + result.rejection();
                break;
            }
            anomaly = audit(game, seats, action, offered, turn, actor, result.events(), energy, position);
            if (action == Game.Action.BRAKE) tallies[seat].brakes++;
            tally(result.events(), seats, tallies, cards, seat, game);
        }
        while (checkpoint < energyAt.length) energyAt[checkpoint++] = new int[]{-1, -1};
        if (game.getWinner() == null) {
            for (int[] sample : energyAt) {
                if (sample[0] < 0) {
                    sample[0] = seats[0].getEnergy();
                    sample[1] = seats[1].getEnergy();
                }
            }
        }
        // A broken match never has a winner; Report also keeps it out of every metric.
        int winner = game.getWinner() == null || !anomaly.isEmpty() ? 0 : game.getWinner() == seats[0] ? 1 : 2;
        int turns = winner == 0 ? Math.min(game.getTurnNumber() - 1, maxTurns) : game.getTurnNumber();
        return new MatchRecord(id, setup.seed(), pair, design, tallies[0].freeze(seats[0]), tallies[1].freeze(seats[1]),
                winner, turns, energyAt, List.copyOf(cards), anomaly, 0);
    }

    private static String audit(Game game, Player[] seats, Game.Action action, Game.Choice offered, int turn,
                                Player actor, List<GameEvent> events, Map<String, Integer> energy,
                                Map<String, Integer> position) {
        if (events.isEmpty()) return "Accepted " + action + " produced no events on turn " + turn;
        int cost = game.getRules().powerupCost();
        if (offered != null) {
            // The resolved move must take the route the choice announced.
            List<Integer> route = action == Game.Action.BRAKE ? offered.brakeRoute() : offered.moveRoute();
            GameEvent first = events.stream().filter(e -> e.kind() == MOVE).findFirst().orElse(null);
            if (first == null || !first.subject().equals(actor.getName()) || first.after() != route.get(0))
                return action + " did not follow the offered route on turn " + turn;
        }
        for (int i = 0; i < events.size(); i++) {
            GameEvent e = events.get(i);
            switch (e.kind()) {
                case REWARD: case RECHARGE: case LOSS: case PAYMENT: case TRANSFER: {
                    Integer known = energy.get(e.subject());
                    if (known == null || known != e.before())
                        return "Energy ledger mismatch for " + e.subject() + " on turn " + turn;
                    if ((e.kind() == REWARD || e.kind() == RECHARGE) && e.after() <= e.before()) return "Reward did not increase energy";
                    if (e.kind() == LOSS && e.after() > e.before()) return "Loss increased energy";
                    if (e.kind() == PAYMENT && e.before() - e.after() != cost) return "Payment differs from price";
                    if (e.kind() == RECHARGE && (e.after() - e.before() != game.getRules().finishRecharge()
                            || !e.subject().equals(actor.getName()) || !actor.atFinish()))
                        return "Recharge differs from the rule on turn " + turn;
                    if (e.kind() == TRANSFER && e.after() < e.before()) {
                        GameEvent credit = i + 1 < events.size() ? events.get(i + 1) : null;
                        if (credit == null || credit.kind() != TRANSFER
                                || credit.after() - credit.before() != e.before() - e.after())
                            return "Transfer did not conserve energy";
                    }
                    energy.put(e.subject(), e.after());
                    break;
                }
                case MOVE: case TRANSPORT: case SWAP: case RESET: {
                    Integer known = position.get(e.subject());
                    if (known == null || known != e.before()) return "Position ledger mismatch for " + e.subject();
                    position.put(e.subject(), e.after());
                    break;
                }
                default:
            }
        }
        List<Player> everyone = new ArrayList<>(game.getBoard().getStationedMonsters());
        everyone.addAll(List.of(seats));
        for (Player p : everyone) {
            if (p.getEnergy() < 0 || energy.get(p.getName()) != p.getEnergy())
                return "Energy ledger differs from state for " + p.getName() + " on turn " + turn;
            if (p.getPosition() < 0 || p.getPosition() >= Constants.BOARD_SIZE
                    || position.get(p.getName()) != p.getPosition())
                return "Position ledger differs from state for " + p.getName() + " on turn " + turn;
        }
        boolean sharedFinish = game.getRules().finishRecharge() > 0 && seats[0].atFinish();
        if (seats[0].getPosition() == seats[1].getPosition() && seats[0].getPosition() != Constants.STARTING_POSITION
                && !sharedFinish)
            return "Both players share cell " + seats[0].getPosition();
        if (seats[0].getRole() == seats[1].getRole()) return "Both players have the same role";
        boolean won = game.getWinner() != null;
        boolean announced = events.get(events.size() - 1).kind() == WIN;
        if (won != announced) return "Winner and WIN event disagree on turn " + turn;
        if (won && !game.getWinner().hasWon()) return "Winner does not meet the victory condition";
        boolean preparation = action == Game.Action.POWER || action == Game.Action.PLAY_CARD
                || action == Game.Action.TRADE_CARD;
        if (preparation && (game.getTurnNumber() != turn || game.getCurrent() != actor) && !won)
            return "A pre-roll action changed the turn";
        boolean waiting = game.getChoice() != null;
        if (waiting && (action != Game.Action.ROLL || game.getTurnNumber() != turn || game.getCurrent() != actor))
            return "A movement choice is pending outside its roll";
        if (!preparation && !waiting && !won
                && (game.getTurnNumber() != turn + 1 || game.getCurrent() == actor))
            return "A completed move did not hand over exactly one turn";
        return "";
    }

    private static void tally(List<GameEvent> events, Player[] seats, Tally[] tallies,
                              List<MatchRecord.CardUse> cards, int seat, Game game) {
        String actor = seats[seat].getName();
        Tally mine = tallies[seat];
        boolean reachedFinish = false;
        for (int i = 0; i < events.size(); i++) {
            GameEvent e = events.get(i);
            Tally t = e.subject().equals(seats[0].getName()) ? tallies[0]
                    : e.subject().equals(seats[1].getName()) ? tallies[1] : null;
            switch (e.kind()) {
                case POWER: if (t != null) { if (e.detail().equals("Purchased")) t.powers++; else t.allyPowers++; } break;
                case REWARD: if (t != null) { t.gained += e.after() - e.before(); if (!e.detail().equals("Card trade")) t.doorsGained++; } break;
                case LOSS: if (t != null) { t.lost += e.before() - e.after(); if (e.after() < e.before()) t.doorsLost++; } break;
                case PAYMENT: if (t != null) t.paid += e.before() - e.after(); break;
                case RECHARGE: if (t != null) { t.recharged += e.after() - e.before(); t.recharges++; } break;
                case TRANSFER:
                    if (t != null) {
                        if (e.after() > e.before()) t.stolenIn += e.after() - e.before();
                        else t.stolenOut += e.before() - e.after();
                    }
                    break;
                case BLOCKED: mine.blocked++; break;
                case CHOICE: mine.choices++; break;
                case SKIP: mine.skips++; break;
                case SPEED: if (t != null && e.after() < e.before()) t.boostedMoves++; break;
                case MOVE:
                    if (t != null && e.before() == Constants.WINNING_POSITION && e.after() < e.before()) t.laps++;
                    break;
                case PLAY: case TRADE: cards.add(cardUse(events, i, seats, seat)); break;
                case DRAW: {
                    mine.draws++;
                    if (i + 1 == events.size() || events.get(i + 1).kind() != HOLD)
                        cards.add(cardUse(events, i, seats, seat));
                    break;
                }
                default:
            }
            if (e.subject().equals(actor) && (e.kind() == MOVE || e.kind() == TRANSPORT || e.kind() == SWAP)
                    && e.after() == Constants.WINNING_POSITION) reachedFinish = true;
        }
        if (reachedFinish && game.getWinner() == null && seats[seat].atFinish()) mine.finishVisits++;
    }

    private static MatchRecord.CardUse cardUse(List<GameEvent> events, int draw, Player[] seats, int seat) {
        String me = seats[seat].getName(), them = seats[1 - seat].getName();
        int energySwing = 0, positionSwing = 0;
        for (int i = draw + 1; i < events.size(); i++) {
            GameEvent e = events.get(i);
            if (e.kind() == TURN || e.kind() == WIN) break;
            int sign = e.subject().equals(me) ? 1 : e.subject().equals(them) ? -1 : 0;
            switch (e.kind()) {
                case REWARD: case LOSS: case TRANSFER: energySwing += sign * (e.after() - e.before()); break;
                case MOVE: case SWAP: case RESET: case TRANSPORT: positionSwing += sign * (e.after() - e.before()); break;
                default:
            }
        }
        return new MatchRecord.CardUse(events.get(draw).detail(), seat + 1, energySwing, positionSwing);
    }

    private static final class Tally {
        final String name;
        final MonsterClass type;
        final Role team;
        final int start;
        int powers, allyPowers, draws, gained, lost, paid, stolenIn, stolenOut, doorsGained, doorsLost,
                finishVisits, laps, blocked, skips, boostedMoves, recharged, recharges, choices, brakes;

        Tally(Player p) {
            name = p.getName();
            type = p.getMonster().type();
            team = p.getOriginalRole();
            start = p.getEnergy();
        }

        MatchRecord.Seat freeze(Player p) {
            return new MatchRecord.Seat(name, type, team, start, p.getEnergy(), p.getPosition(), powers, allyPowers,
                    draws, gained, lost, paid, stolenIn, stolenOut, doorsGained, doorsLost, finishVisits, laps,
                    blocked, skips, boostedMoves, recharged, recharges, choices, brakes);
        }
    }
}
