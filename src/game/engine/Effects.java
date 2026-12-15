package game.engine;

import game.engine.cards.Card;
import game.engine.cells.*;
import game.engine.exceptions.InvalidMoveException;

import java.util.List;

import static game.engine.Constants.*;
import static game.engine.GameEvent.Kind.*;

/** One action's effect context. Only the engine can create it or advance a turn. */
public final class Effects {
    private final Rules rules;
    private final Board board;
    private final Player actor;
    private final Player other;
    private final List<GameEvent> events;
    private final Energy energy;
    private boolean confusedThisTurn;
    private Card drawn;

    Effects(Rules rules, Board board, Player actor, Player other, List<GameEvent> events) {
        this.rules = rules;
        this.board = board;
        this.actor = actor;
        this.other = other;
        this.events = events;
        energy = new Energy(events, rules);
    }

    Card drawn() { return drawn; }
    public Rules rules() { return rules; }

    void power(boolean paid) {
        if (paid) energy.pay(actor);
        events.add(new GameEvent(POWER, actor.getName(), 0, 1, paid ? "Purchased" : "Ally encounter"));
        actor.getMonster().activate(this);
    }

    /** Roll and move the full distance, without a choice. */
    void roll(int dice) {
        rolled(dice);
        advance(distance(dice));
    }

    void rolled(int dice) {
        if (dice < 1 || dice > 6) throw new IllegalArgumentException("Expected a six-sided die");
        events.add(new GameEvent(ROLL, actor.getName(), 0, dice, "Die"));
    }

    /** Cells the actor would move for this die, using a speed charge if one is active. */
    int distance(int dice) { return rules.extraSteps() + actor.getMonster().distance(dice, actor.getSpeedTurns() > 0, rules); }

    /** Move a validated distance, then resolve transports and the final tile. */
    void advance(int distance) {
        List<Integer> stops;
        try {
            stops = board.route(rules, actor, other, distance);
        } catch (InvalidMoveException ex) {
            events.add(new GameEvent(BLOCKED, actor.getName(), actor.getPosition(), actor.getPosition(), ex.getMessage()));
            return;
        }
        if (actor.speedTurns > 0) speed(actor.speedTurns - 1);
        if (stops.isEmpty()) {
            move(actor, actor.getPosition(), MOVE, "No movement");
            return;
        }
        move(actor, stops.get(0), MOVE, "Roll");
        for (int i = 1; i < stops.size(); i++) {
            Cell tile = board.getCellByIndex(actor.getPosition());
            move(actor, stops.get(i), TRANSPORT, tile.getName());
            if (tile instanceof ContaminationSock) energy.lose(actor, rules.slipPenalty(), tile.getName());
        }
        Cell tile = board.getCellByIndex(actor.getPosition());
        if (tile instanceof DoorCell door) door(door);
        else if (tile instanceof MonsterCell encounter) encounter(encounter.getCellMonster());
        else if (tile instanceof CardCell) draw();
    }

    private void move(Player target, int destination, GameEvent.Kind kind, String reason) {
        events.add(new GameEvent(kind, target.getName(), target.getPosition(), destination, reason));
        target.setPosition(destination);
    }

    private void door(DoorCell door) {
        int index = actor.getPosition();
        if (board.isActivated(index)) return;
        boolean positive = actor.getRole() == door.getRole();
        int penalty = door.getEnergy() * rules.opposingDoorPenaltyPercent() / 100;
        if (positive) energy.reward(actor, door.getEnergy(), door.getName());
        else if (penalty > 0 && !energy.lose(actor, penalty, door.getName())) return;
        for (Player station : board.getStationedMonsters()) {
            if (station.getRole() != actor.getRole()) continue;
            if (positive) energy.reward(station, door.getEnergy(), door.getName());
            else if (penalty > 0) energy.lose(station, penalty, door.getName());
        }
        board.activate(index);
        events.add(new GameEvent(DOOR, actor.getName(), index, index, door.getName()));
    }

    private void encounter(Player station) {
        events.add(new GameEvent(ENCOUNTER, actor.getName(), actor.getPosition(), actor.getPosition(), station.getName()));
        if (station.getRole() == actor.getRole()) power(false);
        else if (actor.getEnergy() > station.getEnergy())
            energy.transfer(actor, station, actor.getEnergy() - station.getEnergy());
    }

    private void draw() {
        if (board.cardsRemaining() == 0)
            events.add(new GameEvent(RESHUFFLE, actor.getName(), 0, board.deckSize(), "Deck refilled"));
        drawn = board.drawCard();
        events.add(new GameEvent(DRAW, actor.getName(), board.cardsRemaining() + 1,
                board.cardsRemaining(), drawn.getName()));
        if (rules.holdsCards() && actor.held == null) {
            actor.held = drawn;
            events.add(new GameEvent(HOLD, actor.getName(), 0, 1, drawn.getName()));
        } else {
            drawn.performAction(this);
        }
    }

    void useCard(boolean trade) {
        Card card = actor.held;
        actor.held = null;
        events.add(new GameEvent(trade ? TRADE : PLAY, actor.getName(), 1, 0, card.getName()));
        if (trade) energy.trade(actor);
        else card.performAction(this);
    }

    /** Waiting on the finish below the target: flat energy, no class bonus, instead of a roll. */
    void recharge() {
        energy.recharge(actor, rules.finishRecharge());
    }

    public void speed(int turns) {
        events.add(new GameEvent(SPEED, actor.getName(), actor.speedTurns, turns, "Modified moves left"));
        actor.speedTurns = turns;
    }

    public void freeze() {
        events.add(new GameEvent(FREEZE, other.getName(), other.isFrozen() ? 1 : 0, 1, "Skip next turn"));
        other.setFrozen(true);
    }

    public void chainSteal() {
        steal(rules.schemerSteal());
        for (Player station : board.getStationedMonsters()) energy.transfer(station, actor, rules.schemerStationSteal());
    }

    public void steal(int amount) { energy.transfer(other, actor, amount); }

    /** Reset cards send a token to the start, or back by a fixed setback when the ruleset sets one. */
    public void reset(boolean lucky) {
        Player target = lucky ? other : actor;
        int setback = rules.resetSetback();
        int destination = setback == 0 ? STARTING_POSITION : Math.max(STARTING_POSITION, target.getPosition() - setback);
        Player blocker = lucky ? actor : other;
        if (destination != STARTING_POSITION && blocker.getPosition() == destination) destination--;
        move(target, destination, RESET, setback == 0 ? "Back to start" : "Back " + (target.getPosition() - destination));
    }

    public void swapIfBehind() {
        if (actor.getPosition() >= other.getPosition()) return;
        int position = actor.getPosition();
        move(actor, other.getPosition(), SWAP, "Swap");
        move(other, position, SWAP, "Swap");
    }

    public void shield() {
        if (other.shielded) {
            other.shielded = false;
            events.add(new GameEvent(SHIELD, other.getName(), 1, 0, "Shield removed"));
        }
        events.add(new GameEvent(SHIELD, actor.getName(), actor.shielded ? 1 : 0, 1, "Shield active"));
        actor.shielded = true;
    }

    public void confuse(int duration) {
        confusedThisTurn = true;
        confusion(actor, duration);
        confusion(other, duration);
    }

    private void confusion(Player player, int remaining) {
        int before = player.confusionTurns;
        player.confusionTurns = remaining;
        events.add(new GameEvent(CONFUSION, player.getName(), before, remaining,
                remaining == 0 ? "Role restored" : "Acting as " + player.getRole()));
    }

    void finishTurn() {
        if (confusedThisTurn) return;
        if (actor.isConfused()) confusion(actor, actor.confusionTurns - 1);
        if (other.isConfused()) confusion(other, other.confusionTurns - 1);
    }
}
