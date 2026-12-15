package game.engine;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Cells moved for die faces 1 to 6. Written as six comma-separated numbers, e.g. "2,4,6,8,10,12". */
public record Moves(List<Integer> cells) {
    public Moves {
        cells = List.copyOf(cells);
        if (cells.size() != 6 || cells.stream().anyMatch(c -> c < 0 || c >= Constants.BOARD_SIZE))
            throw new IllegalArgumentException("A move table needs six distances from 0 to 99");
    }

    public static Moves of(int... cells) { return new Moves(Arrays.stream(cells).boxed().toList()); }

    public static Moves parse(String text) {
        return new Moves(Arrays.stream(text.split("[,/ ]+")).map(String::strip).map(Integer::valueOf).toList());
    }

    public int forDie(int die) {
        if (die < 1 || die > 6) throw new IllegalArgumentException("Expected a six-sided die");
        return cells.get(die - 1);
    }

    public double mean() { return cells.stream().mapToInt(Integer::intValue).average().orElse(0); }

    @Override public String toString() { return cells.stream().map(String::valueOf).collect(Collectors.joining("/")); }
}
