package game.gui.factory;

import game.engine.Board;
import game.engine.Constants;
import game.engine.Game;
import javafx.css.PseudoClass;
import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.transform.Scale;

import java.util.function.Consumer;

/** A continuous brass rail behind 100 live tiles. Coordinates always come from the engine. */
public final class RaceBoard extends Region {
    private static final int SIDE = 64;
    private static final int X_STEP = 70;
    private static final int Y_STEP = 74;
    private static final int WIDTH = 748;
    private static final int HEIGHT = 756;
    private static final PseudoClass INSPECT = PseudoClass.getPseudoClass("inspect");
    private final BoardTile[] tiles = new BoardTile[Constants.BOARD_SIZE];
    private final Scale scale = new Scale();
    private final Group art;
    private int cursor;

    public RaceBoard(Game game, Consumer<String> inspect) {
        setMinSize(0, 0);
        setPrefSize(WIDTH, HEIGHT);
        setId("race-board");
        setFocusTraversable(true);
        setAccessibleText("Race board. Arrow keys explore cells. Enter inspects a cell.");
        Canvas track = new Canvas(WIDTH, HEIGHT);
        drawRail(track.getGraphicsContext2D());
        Pane surface = new Pane(track);
        surface.setPrefSize(WIDTH, HEIGHT);
        for (int i = 0; i < tiles.length; i++) {
            BoardTile tile = new BoardTile(game, i, SIDE);
            tiles[i] = tile;
            Board.Coordinate point = Board.coordinate(i);
            tile.relocate(x(point.column()), y(point.row()));
            int index = i;
            tile.setOnMouseClicked(e -> {
                select(index);
                requestFocus();
                inspect.accept(tile.details(game));
            });
            surface.getChildren().add(tile);
        }
        art = new Group(surface);
        art.setManaged(false);
        art.getTransforms().add(scale);
        getChildren().add(art);
        focusedProperty().addListener((obs, old, focused) -> tiles[cursor].pseudoClassStateChanged(INSPECT, focused));
        setOnKeyPressed(e -> {
            Board.Coordinate point = Board.coordinate(cursor);
            int row = point.row(), col = point.column();
            switch (e.getCode()) {
                case UP -> row++;
                case DOWN -> row--;
                case LEFT -> col--;
                case RIGHT -> col++;
                case ENTER, SPACE -> inspect.accept(tiles[cursor].details(game));
                default -> { return; }
            }
            if (row >= 0 && row < Constants.BOARD_ROWS && col >= 0 && col < Constants.BOARD_COLS)
                select(Board.index(row, col));
            e.consume();
        });
    }

    private void select(int index) {
        tiles[cursor].pseudoClassStateChanged(INSPECT, false);
        cursor = index;
        tiles[cursor].pseudoClassStateChanged(INSPECT, isFocused());
        setAccessibleHelp(tiles[cursor].getAccessibleText());
    }

    public void update(Game game) {
        for (BoardTile tile : tiles) tile.update(game);
        if (!isFocused()) select(game.getCurrent().getPosition());
    }

    @Override protected void layoutChildren() {
        double factor = Math.min(getWidth() / WIDTH, getHeight() / HEIGHT);
        scale.setX(factor);
        scale.setY(factor);
        art.setLayoutX((getWidth() - WIDTH * factor) / 2);
        art.setLayoutY((getHeight() - HEIGHT * factor) / 2);
    }

    private static int x(int column) { return 27 + column * X_STEP; }
    private static int y(int row) { return 13 + (Constants.BOARD_ROWS - 1 - row) * Y_STEP; }

    private static void drawRail(GraphicsContext g) {
        g.setFill(Color.web("#090d26"));
        g.fillRoundRect(0, 0, WIDTH, HEIGHT, 32, 32);
        g.setStroke(Color.web("#7b729e"));
        g.setLineWidth(3);
        g.strokeRoundRect(2, 2, WIDTH - 4, HEIGHT - 4, 30, 30);
        g.setLineJoin(StrokeLineJoin.ROUND);
        g.setLineCap(StrokeLineCap.ROUND);
        for (int row = 0; row < Constants.BOARD_ROWS; row++) {
            boolean right = Board.index(row, 1) > Board.index(row, 0);
            int direction = right ? 1 : -1;
            double mid = y(row) + SIDE / 2.0;
            double exit = right ? WIDTH - 14 : 14;
            g.setStroke(Color.web("#67567a"));
            g.setLineWidth(15);
            g.strokeLine(x(0) + 16, mid, x(9) + 48, mid);
            g.setStroke(Color.web("#ffbc60"));
            g.setLineWidth(4);
            if (row < Constants.BOARD_ROWS - 1) {
                double bend = exit - direction * 20;
                g.strokePolyline(new double[]{bend, exit, exit, bend},
                        new double[]{mid, mid, mid - Y_STEP, mid - Y_STEP}, 4);
                double center = mid - Y_STEP / 2.0;
                g.strokePolyline(new double[]{exit - 7, exit, exit + 7},
                        new double[]{center + 5, center - 4, center + 5}, 3);
            }
            g.setFill(Color.web("#ffda86"));
            for (int col = 0; col < 9; col++) {
                double tip = x(col) + SIDE + 3;
                g.fillPolygon(new double[]{tip - direction * 2.6, tip + direction * 3, tip - direction * 2.6},
                        new double[]{mid - 5, mid, mid + 5}, 3);
            }
        }
    }
}
