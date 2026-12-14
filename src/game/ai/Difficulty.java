package game.ai;

/** The three computer opponents. Each plays by the same rules and sees the same state as a human. */
public enum Difficulty {
    EASY("Easy", "Plays legal, readable moves and sometimes picks the weaker option."),
    MEDIUM("Medium", "Weighs energy, position, class strengths, rival progress and risk one turn ahead."),
    HARD("Hard", "Plays out sampled futures of each option and keeps the one that wins most often.");

    private final String displayName;
    private final String description;

    Difficulty(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String displayName() { return displayName; }
    public String description() { return description; }
    @Override public String toString() { return displayName; }
}
