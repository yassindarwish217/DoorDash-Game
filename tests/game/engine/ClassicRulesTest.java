package game.engine;

import game.engine.cards.StartOverCard;
import game.engine.monsters.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.ArrayList;
import java.util.List;

import game.engine.Game.Action;
import static game.engine.Game.Rejection.*;
import static game.engine.GameEvent.Kind.*;
import static game.engine.Role.*;
import static org.junit.jupiter.api.Assertions.*;

/** Goal 03 Classic rules: finish recharge, the brake choice, reset setback and class numbers. */
class ClassicRulesTest {
    private static final Rules CLASSIC = Rules.CLASSIC;
    private final List<GameEvent> events = new ArrayList<>();

    static Game classic(MonsterClass player, MonsterClass opponent, Role side, long seed) throws Exception {
        return new Game(Content.load(), new Game.Setup(side, seed, CLASSIC, player, opponent));
    }

    @Test void everyFactoryMonsterCanPlayOnItsOwnTeam() throws Exception {
        Content data = Content.load();
        for (Role team : Role.values()) {
            for (MonsterClass type : MonsterClass.values()) {
                var candidates = data.roster().stream()
                        .filter(m -> m.getRole() == team && m.type() == type).toList();
                assertEquals(1, candidates.size(), team + " " + type);
                Game game = new Game(data, new Game.Setup(team, 17, CLASSIC, type, type));
                assertSame(candidates.get(0), game.getPlayer().getMonster());
                assertEquals(candidates.get(0).getEnergy(), game.getPlayer().getEnergy());
                assertEquals(type, game.getOpponent().getMonster().type());
                assertEquals(team.opposite(), game.getOpponent().getRole());
            }
        }
    }

    /** First seed whose opening die is at least two, so a brake option can exist. */
    static Game withOpeningDie(MonsterClass player, int atLeast) throws Exception {
        Role side = player == MonsterClass.DASHER ? LAUGHER : SCARER;
        for (long seed = 0; seed < 500; seed++) {
            Game game = classic(player, MonsterClass.DYNAMO, side, seed);
            game.getOpponent().setPosition(60);
            if (die(game) >= atLeast) return game;
        }
        throw new AssertionError("No seed");
    }

    /** The die the current player will roll next, read from an independent copy. */
    static int die(Game game) {
        Game copy = game.snapshot().restore();
        copy.getCurrent().setPosition(10);
        return copy.playTurn().events().get(0).after();
    }

    private static List<GameEvent.Kind> kinds(Game.Result result) {
        return result.events().stream().map(GameEvent::kind).toList();
    }

    @Test void underfundedMonsterOnFinishRechargesInsteadOfRolling() throws Exception {
        Game game = classic(MonsterClass.DYNAMO, MonsterClass.DASHER, SCARER, 1);
        Game reference = game.snapshot().restore();
        Player p = game.getPlayer();
        p.setPosition(99);
        p.setEnergy(1000);
        assertTrue(game.recharging(p));
        Game.Result result = game.playTurn();
        assertEquals(List.of(RECHARGE, TURN), kinds(result));
        assertEquals(1150, p.getEnergy());
        assertEquals(99, p.getPosition());
        assertEquals(0, game.getLastDiceRoll());
        // No die was consumed: the rival's next roll matches a game where the first turn was a frozen skip.
        reference.getPlayer().setFrozen(true);
        reference.playTurn();
        reference.getOpponent().setPosition(game.getOpponent().getPosition());
        assertEquals(reference.playTurn().events().get(0), game.playTurn().events().get(0));
    }

    @Test void rechargeCanWinAndIsNotMultipliedByClass() throws Exception {
        Game game = classic(MonsterClass.DYNAMO, MonsterClass.DASHER, SCARER, 2);
        Player p = game.getPlayer();
        p.setPosition(99);
        p.setEnergy(CLASSIC.winningEnergy() - CLASSIC.finishRecharge());
        Game.Result result = game.playTurn();
        assertEquals(List.of(RECHARGE, WIN), kinds(result));
        assertSame(p, game.getWinner());
        assertEquals(CLASSIC.winningEnergy(), p.getEnergy());
        assertEquals(1, game.getTurnNumber());
        assertEquals(GAME_OVER, game.playTurn().rejection());
    }

    @Test void frozenOnFinishSkipsTheRecharge() throws Exception {
        Game game = classic(MonsterClass.DYNAMO, MonsterClass.DASHER, SCARER, 3);
        Player p = game.getPlayer();
        p.setPosition(99);
        p.setEnergy(100);
        p.setFrozen(true);
        assertEquals(List.of(SKIP, TURN), kinds(game.playTurn()));
        assertEquals(100, p.getEnergy());
    }

    @Test void finishIsSharedOnlyWhenRechargeIsOn() throws Exception {
        for (Rules rules : List.of(CLASSIC, Rules.ORIGINAL)) {
            Game game = new Game(Content.load(), new Game.Setup(SCARER, 4, rules, MonsterClass.DYNAMO, null));
            Player p = game.getPlayer(), rival = game.getOpponent();
            rival.setPosition(99);
            p.setPosition(97);
            events.clear();
            new Effects(rules, game.getBoard(), p, rival, events).advance(4);
            assertEquals(rules == CLASSIC ? 99 : 97, p.getPosition());
            assertEquals(rules == CLASSIC ? 2 : 1, game.getBoard().occupants(99).size());
        }
    }

    @Test void rollWithTwoLegalDestinationsWaitsForTheMover() throws Exception {
        Game game = withOpeningDie(MonsterClass.DYNAMO, 2);
        Player p = game.getPlayer();
        p.setPosition(10);
        int die = die(game);
        Game.Command roll = game.command(Action.ROLL);
        Game.Result rolled = game.submit(roll);
        assertEquals(List.of(ROLL, CHOICE), kinds(rolled));
        Game.Choice choice = game.getChoice();
        assertEquals(new Game.Choice(die, die, List.of(10 + die), List.of(9 + die)), choice);
        assertEquals(10 + die, rolled.events().get(1).before());
        assertEquals(9 + die, rolled.events().get(1).after());
        assertSame(p, game.getCurrent());
        assertEquals(1, game.getTurnNumber());
        assertEquals(10, p.getPosition());
        assertEquals(CHOICE_PENDING, game.submit(game.command(Action.ROLL)).rejection());
        assertEquals(CHOICE_PENDING, game.submit(game.command(Action.POWER)).rejection());
        assertEquals(STALE_TURN, game.submit(new Game.Command(p, 0, Action.BRAKE)).rejection());
        assertEquals(WRONG_ACTOR, game.submit(new Game.Command(game.getOpponent(), 1, Action.BRAKE)).rejection());

        Game branch = game.snapshot().restore();
        assertNotNull(branch.getChoice());
        Game.Result braked = game.submit(game.command(Action.BRAKE));
        assertEquals(braked.events(), branch.submit(branch.command(Action.BRAKE)).events());
        assertEquals(9 + die, p.getPosition());
        assertEquals(MOVE, braked.events().get(0).kind());
        assertEquals(TURN, braked.events().get(braked.events().size() - 1).kind());
        assertNull(game.getChoice());
        assertEquals(2, game.getTurnNumber());
        assertEquals(NO_CHOICE, game.submit(game.command(Action.MOVE)).rejection());
    }

    @Test void moveTakesTheFullDistance() throws Exception {
        Game game = withOpeningDie(MonsterClass.DYNAMO, 2);
        game.getPlayer().setPosition(10);
        int die = die(game);
        game.playTurn();
        game.submit(game.command(Action.MOVE));
        assertEquals(10 + die, game.getPlayer().getPosition());
    }

    @Test void onlyLegalDestinationIsTakenAutomatically() throws Exception {
        Game game = withOpeningDie(MonsterClass.DYNAMO, 2);
        Player p = game.getPlayer();
        p.setPosition(10);
        int die = die(game);
        game.getOpponent().setPosition(10 + die);
        Game.Result result = game.playTurn();
        assertFalse(kinds(result).contains(CHOICE));
        assertFalse(kinds(result).contains(BLOCKED));
        assertEquals(9 + die, p.getPosition());
        assertEquals(2, game.getTurnNumber());
    }

    @Test void noChoiceWhenBrakingIsOff() throws Exception {
        Game game = new Game(Content.load(), new Game.Setup(SCARER, 0, Rules.ORIGINAL, MonsterClass.DYNAMO, null));
        for (int i = 0; i < 40 && game.getWinner() == null; i++) {
            assertFalse(kinds(game.playTurn()).contains(CHOICE));
            assertNull(game.getChoice());
        }
    }

    @Test void speedChargeIsSpentWhenTheChosenMoveHappens() throws Exception {
        Game game = withOpeningDie(MonsterClass.DASHER, 1);
        Player p = game.getPlayer();
        p.setEnergy(CLASSIC.powerupCost());
        game.submit(game.command(Action.POWER));
        assertEquals(CLASSIC.dasherBoostDuration(), p.getSpeedTurns());
        p.setPosition(10);
        Game.Result result = game.playTurn();
        assertEquals(CLASSIC.dasherBoostDuration(), p.getSpeedTurns(), "a pending choice spends nothing");
        assertEquals(List.of(ROLL, CHOICE), kinds(result));
        int die = result.events().get(0).after();
        assertEquals(CLASSIC.dasherBoostMoves().forDie(die), game.getChoice().distance());
        game.submit(game.command(Action.BRAKE));
        assertEquals(CLASSIC.dasherBoostDuration() - 1, p.getSpeedTurns());
    }

    @ParameterizedTest
    @EnumSource(MonsterClass.class)
    void classNumbersFollowTheRuleset(MonsterClass type) {
        Monster m = type.create("X", "", SCARER, 0);
        for (int die = 1; die <= 6; die++) {
            int expected = switch (type) {
                case DASHER -> CLASSIC.dasherMoves().forDie(die);
                case MULTITASKER -> CLASSIC.multitaskerMoves().forDie(die);
                default -> die;
            };
            assertEquals(expected, m.distance(die, false, CLASSIC));
        }
        long reward = switch (type) {
            case DYNAMO -> 150;
            case MULTITASKER -> 275;
            case SCHEMER -> 130;
            default -> 100;
        };
        assertEquals(reward, m.reward(100, CLASSIC));
        assertEquals(type, m.withRole(LAUGHER).type());
        assertEquals(LAUGHER, m.withRole(LAUGHER).getRole());
    }

    @Test void multitaskerFocusRestoresThePlainDie() {
        Monster m = new MultiTasker("M", "", SCARER, 0);
        assertEquals(3, m.distance(4, false, CLASSIC));
        assertEquals(4, m.distance(4, true, CLASSIC));
        assertEquals(List.of(1, 2, 3, 3, 4, 5), CLASSIC.multitaskerMoves().cells());
    }

    @Test void chainStealTakesSeparateAmountsFromRivalAndStations() throws Exception {
        Game game = classic(MonsterClass.SCHEMER, MonsterClass.DYNAMO, SCARER, 5);
        Player p = game.getPlayer(), rival = game.getOpponent();
        p.setEnergy(1000);
        rival.setEnergy(500);
        var stations = game.getBoard().getStationedMonsters();
        stations.get(0).setEnergy(7);
        int stationTotal = 0;
        for (Player s : stations) stationTotal += Math.min(CLASSIC.schemerStationSteal(), s.getEnergy());
        game.submit(game.command(Action.POWER));
        assertEquals(500 - CLASSIC.schemerSteal(), rival.getEnergy());
        assertEquals(0, stations.get(0).getEnergy());
        assertEquals(1000 - CLASSIC.powerupCost() + CLASSIC.schemerSteal() + stationTotal, p.getEnergy());
    }

    @Test void resetCardsUseTheSetbackAndAvoidTheOtherToken() throws Exception {
        Game game = classic(MonsterClass.DYNAMO, MonsterClass.DASHER, SCARER, 6);
        Player me = game.getPlayer(), rival = game.getOpponent();
        Effects effects = new Effects(CLASSIC, game.getBoard(), me, rival, events);
        me.setPosition(20);
        rival.setPosition(50);
        new StartOverCard("Alert", "", 1, true).performAction(effects);
        assertEquals(19, rival.getPosition(), "cell 20 is taken, so the rival stops one short");
        new StartOverCard("Code", "", 1, false).performAction(effects);
        assertEquals(0, me.getPosition());
        new StartOverCard("Alert", "", 1, true).performAction(effects);
        assertEquals(0, rival.getPosition(), "never below the start, which may be shared");
        me.setPosition(40);
        rival.setPosition(10);
        new StartOverCard("Code", "", 1, false).performAction(effects);
        assertEquals(9, me.getPosition(), "a self-setback onto the rival also stops one short");
        assertEquals(List.of(RESET, RESET, RESET, RESET), events.stream().map(GameEvent::kind).toList());
        assertEquals("Back 31", events.get(0).detail());
    }

    @Test void computerBrakesAwayFromTheOtherTeamsDoorAndTakesItsOwn() throws Exception {
        for (int target : new int[]{15, 13}) {
            Game game = withOpeningDie(MonsterClass.DYNAMO, 2);
            int die = die(game);
            game.getPlayer().setPosition(target - die);
            game.playTurn();
            assertNotNull(game.getChoice());
            // 15 is a fresh LAUGHER door (a loss for this SCARER), 13 a fresh SCARER door.
            assertEquals(target == 15 ? Action.BRAKE : Action.MOVE, ComputerPolicy.choose(game));
        }
    }

    @Test void computerBuysPowersWhenTheyPayForThemselves() throws Exception {
        Game dynamo = classic(MonsterClass.DYNAMO, MonsterClass.DASHER, SCARER, 7);
        dynamo.getPlayer().setEnergy(600);
        assertEquals(Action.ROLL, ComputerPolicy.choose(dynamo), "a freeze is worth one turn, less than its price");
        dynamo.getOpponent().setPosition(99);
        dynamo.getOpponent().setEnergy(CLASSIC.winningEnergy() - 100);
        assertEquals(Action.POWER, ComputerPolicy.choose(dynamo), "freeze a rival who would win next turn");

        Game dasher = classic(MonsterClass.DASHER, MonsterClass.DYNAMO, LAUGHER, 8);
        dasher.getPlayer().setEnergy(600);
        assertEquals(Action.POWER, ComputerPolicy.choose(dasher), "Momentum Rush saves more turns than it costs");
        dasher.getPlayer().setPosition(99);
        assertEquals(Action.ROLL, ComputerPolicy.choose(dasher), "no speed is needed while recharging");

        Game schemer = classic(MonsterClass.SCHEMER, MonsterClass.DYNAMO, SCARER, 9);
        schemer.getPlayer().setEnergy(600);
        schemer.getOpponent().setEnergy(0);
        assertEquals(Action.ROLL, ComputerPolicy.choose(schemer), "nothing to take from the rival");
        schemer.getOpponent().setPosition(99);
        schemer.getOpponent().setEnergy(CLASSIC.winningEnergy() - 50);
        assertEquals(Action.POWER, ComputerPolicy.choose(schemer), "theft pushes a winning rival back below the target");
    }
}
