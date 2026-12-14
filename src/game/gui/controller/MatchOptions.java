package game.gui.controller;

import game.ai.Difficulty;
import game.engine.Game;
import game.engine.Role;
import game.engine.Rules;
import game.engine.monsters.MonsterClass;

/** Setup choices stay attached to each participant even when the rival opens the match. */
public record MatchOptions(Role team, MonsterClass hero, MonsterClass rival, Difficulty difficulty,
                           boolean rivalOpens) {
    public static MatchOptions defaults() {
        return new MatchOptions(Role.SCARER, null, null, Difficulty.MEDIUM, false);
    }

    public Game.Setup setup(long seed) {
        return rivalOpens
                ? new Game.Setup(team.opposite(), seed, Rules.CLASSIC, rival, hero)
                : new Game.Setup(team, seed, Rules.CLASSIC, hero, rival);
    }
}
