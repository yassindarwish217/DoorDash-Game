package game.engine;

import game.engine.cells.*;

import java.util.List;

/**
 * The Goal 03 computer, kept as the fixed reference strategy ({@code CPU}) for balance experiments so
 * that Goal 03 results stay reproducible. It reads only public state and submits ordinary commands.
 * The desktop opponents and their difficulty levels live in {@code game.ai}.
 *
 * <p>Movement choice: the destination with the better immediate value, the full move on a tie.
 * Powers: values every power in energy, converting time with the finish recharge (one own turn is
 * worth one recharge). It buys when that value covers the price, or, as the original computer did,
 * whenever it could still win after paying.
 */
public final class ComputerPolicy {
    private ComputerPolicy() {}

    public static Game.Action choose(Game game) {
        if (game.getWinner() != null) throw new IllegalStateException("Game over");
        Game.Choice choice = game.getChoice();
        if (choice != null) {
            return value(game, choice.brakeRoute()) > value(game, choice.moveRoute())
                    ? Game.Action.BRAKE : Game.Action.MOVE;
        }
        if (!game.can(Game.Action.POWER)) return Game.Action.ROLL;
        Rules rules = game.getRules();
        Player me = game.getCurrent();
        boolean surplus = me.getEnergy() >= rules.powerupCost() + rules.winningEnergy();
        return surplus || powerValue(game) >= rules.powerupCost() ? Game.Action.POWER : Game.Action.ROLL;
    }

    /** The original computer: buy only with enough left over to win, always take the full move. */
    public static Game.Action original(Game game) {
        if (game.getChoice() != null) return Game.Action.MOVE;
        return game.can(Game.Action.POWER)
                && game.getCurrent().getEnergy() >= game.getRules().powerupCost() + game.getRules().winningEnergy()
                ? Game.Action.POWER : Game.Action.ROLL;
    }

    /** Estimated energy-equivalent value of buying the current player's power now. */
    static int powerValue(Game game) {
        Rules rules = game.getRules();
        Player me = game.getCurrent();
        Player rival = me == game.getPlayer() ? game.getOpponent() : game.getPlayer();
        double turn = Math.max(1, rules.finishRecharge());
        switch (me.getMonster().type()) {
            case DASHER:
                return me.atFinish() ? 0 : (int) (turn * rules.dasherBoostDuration()
                        * (rules.dasherBoostMoves().mean() - rules.dasherMoves().mean()) / rules.dasherMoves().mean());
            case MULTITASKER:
                return me.atFinish() ? 0 : (int) (turn * rules.multitaskerBoostDuration()
                        * (3.5 - rules.multitaskerMoves().mean()) / rules.multitaskerMoves().mean());
            case DYNAMO:
                if (rival.isFrozen()) return 0;
                return winsNextTurn(rival, rules) ? Integer.MAX_VALUE : (int) turn;
            default:
                int taken = rival.isShielded() ? 0 : Math.min(rules.schemerSteal(), rival.getEnergy());
                if (winsNextTurn(rival, rules) && rival.energyNeeded() + taken > rules.finishRecharge())
                    return Integer.MAX_VALUE;
                // Energy taken from the rival counts twice: the Schemer gains it and the rival loses it.
                int value = 2 * taken;
                for (Player station : game.getBoard().getStationedMonsters())
                    value += Math.min(rules.schemerStationSteal(), station.getEnergy());
                return value;
        }
    }

    /** A rival waiting on the finish who will reach the target with its next recharge. */
    static boolean winsNextTurn(Player rival, Rules rules) {
        return rules.finishRecharge() > 0 && rival.atFinish() && !rival.isFrozen()
                && rival.energyNeeded() <= rules.finishRecharge();
    }

    /** Immediate energy value of a route for the mover, plus a small reward for progress. */
    static int value(Game game, List<Integer> route) {
        Player me = game.getCurrent();
        Rules rules = game.getRules();
        Board board = game.getBoard();
        int value = 0;
        for (int i = 0; i < route.size() - 1; i++)
            if (board.getCellByIndex(route.get(i)) instanceof ContaminationSock && !me.isShielded())
                value -= rules.slipPenalty();
        int end = route.get(route.size() - 1);
        Cell tile = board.getCellByIndex(end);
        if (tile instanceof DoorCell && !board.isActivated(end)) {
            DoorCell door = (DoorCell) tile;
            if (door.getRole() == me.getRole()) value += (int) me.getMonster().reward(door.getEnergy(), rules);
            else if (!me.isShielded()) value -= door.getEnergy() * rules.opposingDoorPenaltyPercent() / 100;
        } else if (tile instanceof MonsterCell) {
            Player station = ((MonsterCell) tile).getCellMonster();
            if (station.getRole() == me.getRole()) value += 60;
            else if (!me.isShielded()) value -= Math.max(0, me.getEnergy() - station.getEnergy());
        } else if (tile instanceof CardCell) value += 20;
        if (end == Constants.WINNING_POSITION)
            value += me.getEnergy() + Math.max(0, value) >= rules.winningEnergy() ? 100_000 : rules.finishRecharge();
        return value + end;
    }
}
