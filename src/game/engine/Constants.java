package game.engine;

import java.util.List;

public final class Constants {
    private Constants() {}

    public static final int BOARD_ROWS = 10;
    public static final int BOARD_COLS = 10;
    public static final int BOARD_SIZE = BOARD_ROWS * BOARD_COLS;
    public static final int STARTING_POSITION = 0;
    public static final int WINNING_POSITION = BOARD_SIZE - 1;
    public static final List<Integer> MONSTER_CELL_INDICES = List.of(2, 18, 34, 54, 82, 88);
    public static final List<Integer> CONVEYOR_CELL_INDICES = List.of(6, 22, 44, 52, 66);
    public static final List<Integer> SOCK_CELL_INDICES = List.of(32, 42, 74, 84, 98);
    public static final List<Integer> CARD_CELL_INDICES = List.of(4, 12, 28, 36, 48, 56, 60, 76, 86, 90);

    public static final int WINNING_ENERGY = 1000;
    public static final int POWERUP_COST = 500;
    public static final int SLIP_PENALTY = 100;
    public static final int MULTITASKER_BONUS = 200;
    public static final int SCHEMER_STEAL = 10;
}
