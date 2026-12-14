package game.engine;

import game.engine.cards.Card;
import game.engine.cells.Cell;
import game.engine.dataloader.DataLoader;
import game.engine.monsters.Monster;

import java.io.IOException;
import java.util.List;

/**
 * Immutable CSV content. Definitions are immutable, so one loaded copy can seed any number of
 * matches; simulations load once instead of rereading three files per game.
 */
public record Content(List<Cell> cells, List<Card> cards, List<Monster> roster) {
    public Content {
        cells = List.copyOf(cells);
        cards = List.copyOf(cards);
        roster = List.copyOf(roster);
    }

    public static Content load() throws IOException {
        return new Content(DataLoader.readCells(), DataLoader.readCards(), DataLoader.readMonsters());
    }

    /** Every monster moved to the other team, keeping class, name and starting energy. */
    public Content mirroredRoster() {
        return new Content(cells, cards, roster.stream().map(m -> m.withRole(m.getRole().opposite())).toList());
    }
}
