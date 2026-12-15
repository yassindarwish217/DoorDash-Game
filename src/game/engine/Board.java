package game.engine;

import game.engine.cards.Card;
import game.engine.cells.*;
import game.engine.exceptions.InvalidMoveException;

import java.util.*;

import static game.engine.Constants.*;

/** Match-owned tile layout, door state and weighted deck. No global draw state. */
public final class Board {
    private final Cell[] cells = new Cell[BOARD_SIZE];
    private final BitSet activated;
    private final List<Player> stations;
    private final List<Card> distribution;
    private final List<Card> deck;
    private final MatchRandom random;
    private final Player first;
    private final Player second;

    Board(List<Cell> tiles, List<Card> cards, List<Player> stations,
          Player first, Player second, MatchRandom random) {
        this.first = first;
        this.second = second;
        this.random = random;
        this.stations = List.copyOf(stations);
        activated = new BitSet();
        var doors = tiles.stream().filter(DoorCell.class::isInstance).iterator();
        var belts = tiles.stream().filter(ConveyorBelt.class::isInstance).iterator();
        var socks = tiles.stream().filter(ContaminationSock.class::isInstance).iterator();
        for (int i = 0; i < BOARD_SIZE; i++)
            cells[i] = i % 2 == 0 ? new Cell("Normal Rest Corridor") : doors.next();
        for (int i : CONVEYOR_CELL_INDICES) cells[i] = belts.next();
        for (int i : SOCK_CELL_INDICES) cells[i] = socks.next();
        for (int i : CARD_CELL_INDICES) cells[i] = new CardCell("Card Cell");
        placeStations();
        List<Card> expanded = new ArrayList<>();
        for (Card card : cards) expanded.addAll(Collections.nCopies(card.getRarity(), card));
        distribution = List.copyOf(expanded);
        deck = new ArrayList<>();
        refill();
    }

    /**
     * Copy for a snapshot, or, with a planning stream, a copy whose undrawn cards are put in a fixed
     * order and reshuffled from that stream, so the copy keeps the deck's contents but not its order.
     */
    Board(Board source, Player first, Player second, MatchRandom planning) {
        this.first = first;
        this.second = second;
        random = planning == null ? source.random.copy() : planning;
        activated = (BitSet) source.activated.clone();
        distribution = source.distribution;
        deck = new ArrayList<>(source.deck);
        if (planning != null) {
            deck.sort(Comparator.comparingInt(distribution::indexOf));
            random.shuffle(deck);
        }
        System.arraycopy(source.cells, 0, cells, 0, BOARD_SIZE);
        stations = source.stations.stream().map(Player::new).toList();
        placeStations();
    }

    private void placeStations() {
        for (int i = 0; i < stations.size(); i++) {
            int index = MONSTER_CELL_INDICES.get(i);
            stations.get(i).setPosition(index);
            cells[index] = new MonsterCell(stations.get(i));
        }
    }

    public record Coordinate(int row, int column) {}

    /** Rows count up from the bottom. Odd rows run right to left. */
    public static Coordinate coordinate(int index) {
        Objects.checkIndex(index, BOARD_SIZE);
        int row = index / BOARD_COLS;
        int col = index % BOARD_COLS;
        return new Coordinate(row, row % 2 == 0 ? col : BOARD_COLS - 1 - col);
    }

    public static int index(int row, int column) {
        Objects.checkIndex(row, BOARD_ROWS);
        Objects.checkIndex(column, BOARD_COLS);
        return row * BOARD_COLS + (row % 2 == 0 ? column : BOARD_COLS - 1 - column);
    }

    public Cell getCellByIndex(int index) { return cells[Objects.checkIndex(index, BOARD_SIZE)]; }
    public boolean isActivated(int index) { return activated.get(Objects.checkIndex(index, BOARD_SIZE)); }
    public List<Player> getStationedMonsters() { return stations; }
    int deckSize() { return distribution.size(); }
    /** Every card of a full deck, each repeated by its rarity: public content from cards.csv. */
    public List<Card> getCardDistribution() { return distribution; }
    public int cardsRemaining() { return deck.size(); }
    /** Undrawn cards in draw order, last drawn first. Persistence verification only. */
    List<Card> undrawn() { return List.copyOf(deck); }
    long deckRandomState() { return random.state(); }
    BitSet activatedDoors() { return (BitSet) activated.clone(); }
    public List<Player> occupants(int index) {
        Objects.checkIndex(index, BOARD_SIZE);
        if (first.getPosition() == index)
            return second.getPosition() == index ? List.of(first, second) : List.of(first);
        return second.getPosition() == index ? List.of(second) : List.of();
    }

    void activate(int index) { activated.set(index); }

    private void refill() {
        deck.addAll(distribution);
        random.shuffle(deck);
    }

    Card drawCard() {
        if (deck.isEmpty()) refill();
        return deck.remove(deck.size() - 1);
    }

    /** Same as route, or null when the move is blocked. */
    List<Integer> legalRoute(Rules rules, Player actor, Player opponent, int distance) {
        try {
            return route(rules, actor, opponent, distance);
        } catch (InvalidMoveException blocked) {
            return null;
        }
    }

    /**
     * Every stop of a move of the given length, ending with the final tile after transports.
     * Validates all stops before spending movement charges or applying any tile effect.
     */
    List<Integer> route(Rules rules, Player actor, Player opponent, int distance) throws InvalidMoveException {
        if (distance < 0) throw new IllegalArgumentException("Negative distance");
        if (distance == 0) return List.of();
        int raw = actor.getPosition() + distance;
        int stop = actor.atFinish() ? raw % BOARD_SIZE : Math.min(raw, WINNING_POSITION);
        List<Integer> route = new ArrayList<>();
        while (true) {
            if (stop < 0 || stop >= BOARD_SIZE || route.contains(stop))
                throw new InvalidMoveException("Invalid transport route");
            if (stop != STARTING_POSITION && stop == opponent.getPosition()
                    && !(stop == WINNING_POSITION && rules.finishRecharge() > 0))
                throw new InvalidMoveException("Occupied cell " + stop);
            route.add(stop);
            if (!(cells[stop] instanceof TransportCell transport)) return route;
            stop += transport.getEffect();
        }
    }
}
