package game.progress;

import game.engine.*;
import game.engine.cells.Cell;
import game.engine.cells.DoorCell;
import game.engine.monsters.MonsterClass;

import java.util.*;

import static game.engine.GameEvent.Kind.*;

/**
 * The guided first match. It is a real, short match on the normal engine, with a fixed seed, so the
 * same situations always appear: Cragvolt (a Scarer Dynamo) against Skimfin (a Laugher Dasher). Each
 * turn the coach names one action and only that action is enabled; the practice rival follows the
 * same simple script. Lessons open when their situation first happens, so the player learns each
 * rule by doing it. TutorialTest proves every topic is reached and the player wins.
 *
 * <p>Tutorial progress is stored with the preferences, never in the competitive statistics.
 */
public final class Tutorial {
    public static final long SEED = 383;

    public static Game.Setup setup() {
        return new Game.Setup(Role.SCARER, SEED, Rules.TUTORIAL, MonsterClass.DYNAMO, MonsterClass.DASHER);
    }

    public enum Topic { MOVEMENT, TEAMS, ENERGY, SPECIAL_CELLS, STRATEGY, ABILITIES, STATUSES, CARDS, WINNING }

    public record Lesson(Topic topic, String title, String text) {}

    private final Game game;
    private final EnumSet<Topic> taught = EnumSet.noneOf(Topic.class);
    private boolean powered;

    /** One guided run over the given match, which must come from {@link #setup()}. */
    public Tutorial(Game game) { this.game = Objects.requireNonNull(game); }

    public Game game() { return game; }
    public Set<Topic> taught() { return Collections.unmodifiableSet(taught); }

    /** The single action the coach asks for, for whichever seat is acting. */
    public Game.Action expected() {
        Game.Choice choice = game.getChoice();
        boolean learner = game.getCurrent() == game.getPlayer();
        if (choice != null) {
            if (!learner) return Game.Action.MOVE;
            return door(game, choice.brakeDestination()) > door(game, choice.moveDestination())
                    ? Game.Action.BRAKE : Game.Action.MOVE;
        }
        // One purchase only: after the freeze the energy target matters more than another one.
        if (learner && !powered && game.can(Game.Action.POWER)) return Game.Action.POWER;
        return Game.Action.ROLL;
    }

    /** Door value for the actor at a cell: positive when fresh and matching, negative when it costs. */
    static int door(Game game, int index) {
        Cell cell = game.getBoard().getCellByIndex(index);
        if (!(cell instanceof DoorCell door) || game.getBoard().isActivated(index)) return 0;
        return door.getRole() == game.getCurrent().getRole() ? door.getEnergy() : -door.getEnergy();
    }

    /** What to press now, and why. */
    public String instruction() {
        Player me = game.getPlayer();
        if (game.getWinner() != null) return "Match won. Well done!";
        if (game.getCurrent() != me) return "Watch the practice rival take its turn.";
        Game.Action next = expected();
        Game.Choice choice = game.getChoice();
        return switch (next) {
            case POWER -> "Press P (or Power) to spend " + game.getRules().powerupCost()
                    + " energy and freeze Skimfin for a turn.";
            case MOVE -> {
                int gain = door(game, choice.moveDestination());
                yield "Press M to move to cell " + choice.moveDestination()
                        + (gain > 0 ? ": a fresh Scarer door pays you." : gain < 0 ? "." : ", the safer stop this time.");
            }
            case BRAKE -> "Press B to brake on cell " + choice.brakeDestination()
                    + (door(game, choice.brakeDestination()) > 0 ? ": stopping short lands on a fresh Scarer door."
                    : ": stopping short avoids a costly Laugher door.");
            default -> game.recharging(me) ? "Press R to recharge " + game.getRules().finishRecharge()
                    + " energy on the finish." : me.isFrozen() ? "Press R to thaw and skip this turn."
                    : "Press R (or Roll) to roll the die.";
        };
    }

    /** Lessons for the state before the first command. */
    public List<Lesson> opening() {
        taught.add(Topic.MOVEMENT);
        return List.of(lesson(Topic.MOVEMENT, game));
    }

    /** Records an accepted result and returns the lessons it opened, in teaching order, never repeated. */
    public List<Lesson> accept(List<GameEvent> events) {
        String me = game.getPlayer().getName();
        EnumSet<Topic> found = EnumSet.noneOf(Topic.class);
        for (GameEvent e : events) {
            boolean mine = e.subject().equals(me);
            switch (e.kind()) {
                case POWER -> { if (mine && e.detail().equals("Purchased")) powered = true; }
                case DOOR -> found.add(Topic.TEAMS);
                case REWARD -> { if (mine) found.add(Topic.ENERGY); }
                case TRANSPORT, ENCOUNTER -> found.add(Topic.SPECIAL_CELLS);
                case CHOICE -> { if (mine) found.add(Topic.STRATEGY); }
                case FREEZE, SHIELD, CONFUSION, SPEED -> found.add(Topic.STATUSES);
                case DRAW -> found.add(Topic.CARDS);
                case WIN -> found.add(Topic.WINNING);
                default -> { }
            }
        }
        Player learner = game.getPlayer();
        if (game.getWinner() == null && game.getCurrent() == learner && expected() == Game.Action.POWER)
            found.add(Topic.ABILITIES);
        if (learner.getPosition() >= 70 || learner.getEnergy() >= game.getRules().winningEnergy()) found.add(Topic.WINNING);
        found.removeAll(taught);
        taught.addAll(found);
        List<Lesson> fresh = new ArrayList<>();
        for (Topic topic : found) fresh.add(lesson(topic, game));
        return fresh;
    }

    public static Lesson lesson(Topic topic, Game game) {
        Rules r = game.getRules();
        return switch (topic) {
            case MOVEMENT -> new Lesson(topic, "Moving", "You are Cragvolt, waiting on cell 0. The brass rail winds "
                    + "from 0 to 99, left to right, then back. Each roll moves you the die value plus "
                    + r.extraSteps() + " steps in this practice race.");
            case TEAMS -> new Lesson(topic, "Two teams", "Fang doors belong to Scarers, like you. Smile doors belong "
                    + "to Laughers, like Skimfin. A fresh door of your team pays energy; the other team's costs you. "
                    + "Each door pays only once, then shows an X.");
            case ENERGY -> new Lesson(topic, "Energy", "Energy is shown on your meter. You need " + r.winningEnergy()
                    + " to win here, and spend it on powers. Dynamos like you earn one and a half times every door.");
            case SPECIAL_CELLS -> new Lesson(topic, "Special cells", "Teal belts carry you forward. Red warning signs "
                    + "slide you back and cost " + r.slipPenalty() + " energy. Green stations hold monsters: an ally grants a "
                    + "free power, a rival takes energy. Click or use arrow keys and Enter on any cell to inspect it.");
            case STRATEGY -> new Lesson(topic, "Move or brake", "When two stops are legal you choose: move the full "
                    + "roll (M) or brake one cell early (B). Both stops glow on the board. Pick the tile that helps you.");
            case ABILITIES -> new Lesson(topic, "Your power", "Every class has a power. Cragvolt's Frost freezes the rival "
                    + "so its next turn is skipped. It costs " + r.powerupCost() + " energy, once per turn, before you roll.");
            case STATUSES -> new Lesson(topic, "Statuses", "Status badges sit on each panel with turns left: frost skips "
                    + "a turn, a shield blocks one loss, confusion swaps which doors help, and boosts speed up moves.");
            case CARDS -> new Lesson(topic, "Cards", "Gold tiles draw a card. Here cards resolve at once: swaps, steals, "
                    + "shields, confusion or a slide back. In Strategy you hold one public card and play it before rolling. "
                    + "Press C any time to read every card.");
            case WINNING -> new Lesson(topic, "Winning", "Reach cell 99 holding " + r.winningEnergy() + " energy. "
                    + "Overshoots stop at 99. If you arrive short, press R on the finish to recharge "
                    + r.finishRecharge() + " each turn.");
        };
    }
}
