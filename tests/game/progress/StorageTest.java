package game.progress;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class StorageTest {
    static final Map<String, String> BODY = new LinkedHashMap<>();
    static {
        BODY.put("name", "Nour = \"night\" \\ shift\nline two\ttab é ✓");
        BODY.put("count", "12");
    }

    @Test void roundTripKeepsEveryCharacter(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("deep/folder/a.save");
        assertNull(Storage.write(file, "test", 1, BODY));
        var loaded = Storage.read(file, "test", 1);
        assertEquals(Storage.Status.OK, loaded.status());
        assertEquals(BODY, loaded.data());
        try (var listing = Files.list(file.getParent())) {
            assertEquals(1, listing.count(), "no temporary files are left behind");
        }
    }

    @Test void missingFileIsReportedNotCreated(@TempDir Path dir) {
        var loaded = Storage.read(dir.resolve("none.save"), "test", 1);
        assertEquals(Storage.Status.MISSING, loaded.status());
        assertFalse(Files.exists(dir.resolve("none.save")));
    }

    @Test void truncatedEmptyAndFlippedFilesAreDamaged(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("a.save");
        Storage.write(file, "test", 1, BODY);
        byte[] bytes = Files.readAllBytes(file);
        for (int cut : new int[]{0, 10, bytes.length / 2, bytes.length - 3}) {
            Files.write(file, java.util.Arrays.copyOf(bytes, cut));
            assertEquals(Storage.Status.DAMAGED, Storage.readOne(file, "test", 1).status(), "cut at " + cut);
        }
        byte[] flipped = bytes.clone();
        int at = new String(bytes, StandardCharsets.UTF_8).indexOf("count=12") + 6;
        flipped[at] = '3';
        Files.write(file, flipped);
        assertEquals(Storage.Status.DAMAGED, Storage.readOne(file, "test", 1).status());
        Files.write(file, new byte[]{(byte) 0xC3, 0x28, 0x00, (byte) 0xFF});
        assertEquals(Storage.Status.DAMAGED, Storage.readOne(file, "test", 1).status());
        Files.writeString(file, "format=other\nversion=1\n");
        assertEquals(Storage.Status.DAMAGED, Storage.readOne(file, "test", 1).status());
    }

    @Test void damagedMainFallsBackToTheBackup(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("a.save");
        Storage.write(file, "test", 1, Map.of("count", "1"));
        Storage.write(file, "test", 1, Map.of("count", "2"));
        assertTrue(Files.exists(Storage.backup(file)));
        Files.writeString(file, Files.readString(file).substring(0, 30));
        var loaded = Storage.read(file, "test", 1);
        assertEquals(Storage.Status.RECOVERED, loaded.status());
        assertEquals("1", loaded.data().get("count"));
        assertFalse(loaded.message().isEmpty());
    }

    @Test void writingOverADamagedFileKeepsItAside(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("a.save");
        Files.writeString(file, "half a file");
        Path kept = Storage.write(file, "test", 1, BODY);
        assertNotNull(kept);
        assertEquals("half a file", Files.readString(kept));
        assertTrue(kept.getFileName().toString().startsWith("a.save.damaged-"));
        assertEquals(Storage.Status.OK, Storage.read(file, "test", 1).status());
    }

    @Test void newerFilesAreNeverReadOrOverwrittenSilently(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("a.save");
        Storage.write(file, "test", 7, BODY);
        String newer = Files.readString(file);
        var loaded = Storage.read(file, "test", 1);
        assertEquals(Storage.Status.NEWER, loaded.status());
        assertEquals(7, loaded.version());
        assertTrue(loaded.data().isEmpty());
        Path kept = Storage.write(file, "test", 1, Map.of("count", "1"));
        assertTrue(kept.getFileName().toString().startsWith("a.save.v7-"));
        assertEquals(newer, Files.readString(kept));
    }

    @Test void reservedKeysAreRejected(@TempDir Path dir) {
        assertThrows(IllegalArgumentException.class, () -> Storage.write(dir.resolve("a"), "t", 1, Map.of("checksum", "x")));
        assertThrows(IllegalArgumentException.class, () -> Storage.write(dir.resolve("a"), "t", 1, Map.of("bad key", "x")));
    }

    @Test void retiredFilesAreKeptButNeverOfferedAgain(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("a.save");
        Storage.write(file, "test", 1, Map.of("count", "1"));
        Storage.write(file, "test", 1, BODY);
        Storage.retire(file);
        assertFalse(Files.exists(file));
        assertFalse(Files.exists(Storage.backup(file)));
        assertTrue(Files.exists(dir.resolve("a.save.finished")));
        assertTrue(Files.exists(dir.resolve("a.save.bak.finished")));
        assertEquals(Storage.Status.MISSING, Storage.read(file, "test", 1).status());
    }
}
