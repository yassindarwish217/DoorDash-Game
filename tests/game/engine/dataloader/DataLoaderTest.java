package game.engine.dataloader;

import game.engine.exceptions.InvalidCSVFormat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.BufferedReader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

class DataLoaderTest {
    private BufferedReader input(String text) { return new BufferedReader(new StringReader(text)); }

    @Test void classpathResources() throws Exception {
        assertEquals(8, DataLoader.readMonsters().size());
        assertEquals(8, DataLoader.readCards().size());
        assertEquals(60, DataLoader.readCells().size());
    }

    @ParameterizedTest
    @ValueSource(strings={"", "SHIELD,A,B,0", "SWAPPER,A,B,2,x", "CONFUSION,x,y,1",
            "STARTOVER,x,y,2,maybe", "UNKNOWN,x,y,1,2", "ENERGYSTEAL,x,y,1,-5",
            "SHIELD,x,y,2147483647", "SHIELD,x,,2", "SHIELD,x,Y,2\nSHIELD,x,Z,3"})
    void rejectsBadDeck(String value) {
        assertThrows(InvalidCSVFormat.class, () -> DataLoader.cards(input(value)));
    }

    @ParameterizedTest
    @ValueSource(strings={"door,BAD,1", "door,SCARER,no", "belt,0", "belt,100", "sock,-33",
            "door,SCARER,10", "bad"})
    void rejectsBadLayout(String value) {
        assertThrows(InvalidCSVFormat.class, () -> DataLoader.cells(input(value)));
    }

    @ParameterizedTest
    @ValueSource(strings={"DYNAMO,x,y,SCARER,-1", "NONE,x,y,SCARER,3", "DASHER,x,y,OTHER,1",
            "DASHER,x,y,LAUGHER,1", "a,b"})
    void rejectsBadRoster(String value) {
        assertThrows(InvalidCSVFormat.class, () -> DataLoader.monsters(input(value)));
    }

    @Test void diagnosticIdentifiesSourceAndLine() {
        var error = assertThrows(InvalidCSVFormat.class,
                () -> DataLoader.cards(input("SHIELD,A,B,1\nCONFUSION,A,B,2")));
        assertTrue(error.getMessage().contains("cards.csv:2"));
        assertEquals("CONFUSION,A,B,2", error.getInputLine());
    }
}
