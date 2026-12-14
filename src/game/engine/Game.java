package game.engine;

import game.engine.cards.Card;
import game.engine.dataloader.DataLoader;
import game.engine.monsters.Monster;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import static game.engine.GameEvent.Kind.*;

/** Single-writer match. UI, computer and headless callers use the same commands. */
public final class Game {
    public enum Action { POWER, ROLL }
    public enum Rejection { GAME_OVER, WRONG_ACTOR, STALE_TURN, FROZEN, ALREADY_USED, INSUFFICIENT_ENERGY }

    /** Capture actor identity and turn when scheduling input, including delayed computer actions. */
    public record Command(Player actor, int turn, Action action) {
        public Command {
            Objects.requireNonNull(actor);
            Objects.requireNonNull(action);
        }
    }

    public record Result(Rejection rejection, List<GameEvent> events, Card drawn) {
        public Result { events = List.copyOf(events); }
        public boolean accepted() { return rejection == null; }
    }

    private final long seed;
    private final MatchRandom dice;
    private final Board board;
    private final Player player;
    private final Player opponent;
    private Player current;
    private int lastDiceRoll;
    private int turn = 1;
    private boolean powerUsed;

    public Game(Role side) throws IOException { this(side, new Random().nextLong()); }

    public Game(Role side, long seed) throws IOException {
        this.seed = seed;
        MatchRandom setup = new MatchRandom(seed);
        dice = new MatchRandom(setup.nextLong());
        MatchRandom deck = new MatchRandom(setup.nextLong());
        List<Monster> roster = DataLoader.readMonsters();
        setup.shuffle(roster);
        player = select(roster, Objects.requireNonNull(side));
        opponent = select(roster, side.opposite());
        current = player;
        board = new Board(DataLoader.readCells(), DataLoader.readCards(),
                roster.stream().map(Player::new).toList(), player, opponent, deck);
    }

    private static Player select(List<Monster> roster, Role side) {
        Monster selected = roster.stream().filter(m -> m.getRole() == side).findFirst().orElseThrow();
        roster.remove(selected);
        return new Player(selected);
    }

    private Game(Game source) {
        seed = source.seed;
        dice = source.dice.copy();
        player = new Player(source.player);
        opponent = new Player(source.opponent);
        board = new Board(source.board, player, opponent);
        current = source.current == source.player ? player : opponent;
        turn = source.turn;
        lastDiceRoll = source.lastDiceRoll;
        powerUsed = source.powerUsed;
    }

    /** Opaque in-memory checkpoint. Each restore is independent, even mid-turn. */
    public static final class Snapshot {
        private final Game state;
        private Snapshot(Game game) { state = new Game(game); }
        public Game restore() { return new Game(state); }
    }

    public Snapshot snapshot() { return new Snapshot(this); }
    public long getSeed() { return seed; }
    public Board getBoard() { return board; }
    public Player getPlayer() { return player; }
    public Player getOpponent() { return opponent; }
    public Player getCurrent() { return current; }
    public int getLastDiceRoll() { return lastDiceRoll; }
    public int getTurnNumber() { return turn; }
    public boolean isPowerUsed() { return powerUsed; }
    public Player getWinner() {
        if (player.hasWon()) return player;
        return opponent.hasWon() ? opponent : null;
    }

    public Command command(Action action) { return new Command(current, turn, action); }

    /** Returns null for a legal command. Checking legality consumes no randomness. */
    public Rejection rejection(Command command) {
        if (getWinner() != null) return Rejection.GAME_OVER;
        if (command.turn() != turn) return Rejection.STALE_TURN;
        if (command.actor() != current) return Rejection.WRONG_ACTOR;
        if (command.action() == Action.POWER) {
            if (current.isFrozen()) return Rejection.FROZEN;
            if (powerUsed) return Rejection.ALREADY_USED;
            if (current.getEnergy() < Constants.POWERUP_COST) return Rejection.INSUFFICIENT_ENERGY;
        }
        return null;
    }

    public boolean can(Action action) { return rejection(command(action)) == null; }

    /** Rejected input has no side effects. A legal roll always spends one turn, even if blocked. */
    public Result submit(Command command) {
        Rejection rejected = rejection(command);
        if (rejected != null) return new Result(rejected, List.of(), null);
        List<GameEvent> events = new ArrayList<>();
        Player other = current == player ? opponent : player;
        Effects effects = new Effects(board, current, other, events);
        if (command.action() == Action.POWER) {
            effects.power(true);
            powerUsed = true;
        } else {
            if (current.isFrozen()) {
                current.setFrozen(false);
                lastDiceRoll = 0;
                events.add(new GameEvent(SKIP, current.getName(), 1, 0, "Thawed"));
            } else {
                lastDiceRoll = dice.nextInt(6) + 1;
                effects.roll(lastDiceRoll);
            }
            effects.finishTurn();
            if (getWinner() == null) {
                current = other;
                powerUsed = false;
                turn++;
                events.add(new GameEvent(TURN, current.getName(), turn - 1, turn, "Next turn"));
            }
        }
        Player winner = getWinner();
        if (winner != null) events.add(new GameEvent(WIN, winner.getName(), turn, turn, "Victory"));
        return new Result(null, events, effects.drawn());
    }

    /** Convenience for immediate, synchronous roll or thaw. */
    public Result playTurn() { return submit(command(Action.ROLL)); }
}
