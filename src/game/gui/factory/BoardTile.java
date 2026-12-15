package game.gui.factory;

import game.engine.*;
import game.engine.cells.*;
import javafx.css.PseudoClass;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

/** One persistent tile. Occupants temporarily cover the art, while the tooltip retains the effect. */
public final class BoardTile extends StackPane {
    private static final PseudoClass MOVE = PseudoClass.getPseudoClass("move");
    private static final PseudoClass BRAKE = PseudoClass.getPseudoClass("brake");
    private final int index;
    private final int size;
    private final Cell cell;
    private final Tooltip hint = Factory.hint("");
    private final Label value = Factory.label("", "value");
    private final StackPane icon = new StackPane();
    private final HBox tokens = new HBox();
    private final Label endpoint = Factory.label("", "endpoint");
    private boolean spent;
    private boolean firstHere;
    private boolean secondHere;

    public BoardTile(Game game, int index, int size) {
        this.index = index;
        this.size = size;
        cell = game.getBoard().getCellByIndex(index);
        setMinSize(size, size);
        setMaxSize(size, size);
        setPrefSize(size, size);
        getStyleClass().add("tile");
        Label number = Factory.label(String.valueOf(index), "number");
        setAlignment(number, Pos.TOP_LEFT);
        setAlignment(value, Pos.BOTTOM_CENTER);
        setMargin(number, new Insets(2, 0, 0, 4));
        setMargin(value, new Insets(0, 0, 2, 0));
        tokens.setAlignment(Pos.BOTTOM_CENTER);
        getChildren().addAll(icon, number, value, tokens, endpoint);
        setAlignment(endpoint, Pos.TOP_RIGHT);
        setMargin(endpoint, new Insets(3, 4, 0, 0));
        setId("cell-" + index);
        if (index == 0) endpoint.setText("Start");
        if (index == Constants.WINNING_POSITION) endpoint.setText("Finish");
        Tooltip.install(this, hint);
        illustrate(game);
        update(game);
    }

    private void illustrate(Game game) {
        Node drawing;
        String style;
        String text;
        if (index == Constants.WINNING_POSITION) {
            DoorCell door = (DoorCell) cell;
            spent = game.getBoard().isActivated(index);
            style = "finish";
            drawing = Symbol.FINISH.draw(size * .42);
            value.setText(spent ? "Used" : String.valueOf(door.getEnergy()));
            text = "Finish · " + game.getRules().winningEnergy() + " energy\n" + door.getRole()
                    + " door · " + (spent ? "Used" : door.getEnergy() + " energy");
        } else if (cell instanceof DoorCell door) {
            spent = game.getBoard().isActivated(index);
            boolean scarer = door.getRole() == Role.SCARER;
            style = spent ? "spent" : scarer ? "scarer" : "laugher";
            drawing = (spent ? Symbol.SPENT : scarer ? Symbol.SCARER : Symbol.LAUGHER).draw(size * .49);
            value.setText(spent ? "Used" : String.valueOf(door.getEnergy()));
            text = door.getRole() + " door · " + (spent ? "Already used" : door.getEnergy() + " energy")
                    + (spent ? "" : "\nMatching roles earn energy. Other roles lose energy.");
        } else if (cell instanceof TransportCell transport) {
            boolean belt = cell instanceof ConveyorBelt;
            style = belt ? "belt" : "spill";
            drawing = (belt ? Symbol.BELT : Symbol.SPILL).draw(size * .46);
            value.setText((belt ? "+" : "") + transport.getEffect());
            text = value.getText() + " cells" + (belt ? "" : " · −" + game.getRules().slipPenalty() + " energy");
        } else if (cell instanceof MonsterCell station) {
            style = "station";
            drawing = Factory.portrait(station.getCellMonster().getMonster(), size * .65);
            text = station.getCellMonster().getRole() + " · Monster station";
        } else if (cell instanceof CardCell) {
            style = "draw";
            drawing = Symbol.CARD.draw(size * .58);
            text = game.getRules().holdsCards() ? "Hold one card. If full, resolve the draw now."
                    : "Draw a card. Its effect resolves immediately.";
        } else if (index == 0) {
            style = "launch";
            drawing = Symbol.FLAG.draw(size * .58);
            text = "Start · Follow the arrows toward cell 99.";
        } else {
            hint.setText("Cell " + index + " · No effect");
            setAccessibleText(hint.getText());
            return;
        }
        getStyleClass().setAll("tile", style);
        icon.getChildren().setAll(drawing);
        if (index == 0) icon.setPadding(new Insets(14, 0, 0, 0));
        else if (index == Constants.WINNING_POSITION) icon.setPadding(new Insets(0, 0, 1, 0));
        else icon.setPadding(value.getText().isEmpty() ? new Insets(14, 0, 0, 8) : new Insets(0, 0, 9, 21));
        hint.setText("Cell " + index + " · " + cell.getName() + "\n" + text);
        setAccessibleText(hint.getText());
    }

    public void update(Game game) {
        if (cell instanceof DoorCell && spent != game.getBoard().isActivated(index)) illustrate(game);
        if (cell instanceof MonsterCell station) {
            Player npc = station.getCellMonster();
            hint.setText("Cell " + index + " · " + npc.getName() + "\n" + npc.getRole() + " · " + npc.getEnergy() + " energy"
                    + "\nAllies get a free power. Rivals lose energy above the station balance.");
            setAccessibleText(hint.getText());
        }
        Game.Choice choice = game.getChoice();
        pseudoClassStateChanged(MOVE, choice != null && choice.moveDestination() == index);
        pseudoClassStateChanged(BRAKE, choice != null && choice.brakeDestination() == index);
        occupants(game, game.getPlayer().getPosition() == index, game.getOpponent().getPosition() == index);
    }

    public void clearChoice() {
        pseudoClassStateChanged(MOVE, false);
        pseudoClassStateChanged(BRAKE, false);
    }

    void occupants(Game game, boolean first, boolean second) {
        if (firstHere == first && secondHere == second) return;
        firstHere = first;
        secondHere = second;
        icon.setVisible(!first && !second);
        value.setVisible(!first && !second);
        tokens.getChildren().clear();
        boolean shared = first && second;
        tokens.setPadding(shared ? new Insets(0, 0, 4, 0) : new Insets(0, 0, 1, 8));
        double diameter = shared ? size / 2.0 : size - 20;
        if (first) addToken(game.getPlayer(), diameter);
        if (second) addToken(game.getOpponent(), diameter);
    }

    public String details(Game game) {
        StringBuilder text = new StringBuilder(hint.getText());
        for (Player player : game.getBoard().occupants(index))
            text.append("\n").append(player.getName()).append(" · ").append(player.getRole())
                    .append(" · ").append(player.getEnergy()).append(" energy");
        return text.toString();
    }

    private void addToken(Player player, double diameter) {
        StackPane chip = new StackPane(Factory.portrait(player.getMonster(), diameter));
        chip.setMaxHeight(diameter);
        chip.setPrefSize(diameter, diameter);
        chip.getStyleClass().add("chip");
        tokens.getChildren().add(chip);
    }
}
