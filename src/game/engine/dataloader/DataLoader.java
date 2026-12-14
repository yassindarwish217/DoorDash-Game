package game.engine.dataloader;

import game.engine.Role;
import game.engine.cards.*;
import game.engine.cells.*;
import game.engine.exceptions.InvalidCSVFormat;
import game.engine.monsters.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;

import static game.engine.Constants.*;

/** Reads the game's simple, unquoted UTF-8 CSV format, preferring local overrides. */
public final class DataLoader {
    private DataLoader() {}

    private static BufferedReader open(String file) throws IOException {
        Path path = Path.of(file);
        if (Files.exists(path)) return Files.newBufferedReader(path, StandardCharsets.UTF_8);
        InputStream stream = DataLoader.class.getResourceAsStream("/" + file);
        if (stream == null) throw new IOException("Missing game data: " + file);
        return new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
    }

    public static List<Card> readCards() throws IOException {
        try (var input = open("cards.csv")) { return cards(input); }
    }

    public static List<Cell> readCells() throws IOException {
        try (var input = open("cells.csv")) { return cells(input); }
    }

    public static List<Monster> readMonsters() throws IOException {
        try (var input = open("monsters.csv")) { return monsters(input); }
    }

    private static <T> List<T> rows(BufferedReader input, String file, int nameColumn,
                                    Function<String[], T> parse) throws IOException {
        List<T> result = new ArrayList<>();
        Set<String> names = new HashSet<>();
        for (String line; (line = input.readLine()) != null;) {
            String[] fields = line.split(",", -1);
            try {
                for (int i = 0; i < fields.length; i++) {
                    fields[i] = fields[i].strip();
                    if (fields[i].isEmpty()) throw new IllegalArgumentException("Empty field");
                }
                T item = parse.apply(fields);
                if (!names.add(fields[nameColumn])) throw new IllegalArgumentException("Duplicate name");
                result.add(item);
            } catch (IllegalArgumentException error) {
                throw new InvalidCSVFormat(file + ":" + (result.size() + 1) + " " + error.getMessage(), line);
            }
        }
        if (result.isEmpty()) throw new InvalidCSVFormat(file + " is empty", "");
        return result;
    }

    private static void require(boolean valid, String reason) {
        if (!valid) throw new IllegalArgumentException(reason);
    }

    private static int positive(String value) {
        int n = Integer.parseInt(value);
        require(n > 0, "Expected positive integer");
        return n;
    }

    static List<Card> cards(BufferedReader input) throws IOException {
        List<Card> cards = rows(input, "cards.csv", 1, f -> {
            int width = f[0].equals("SHIELD") || f[0].equals("SWAPPER") ? 4 : 5;
            require(f.length == width, "Wrong card field count");
            int rarity = positive(f[3]);
            return switch (f[0]) {
                case "SHIELD" -> new ShieldCard(f[1], f[2], rarity);
                case "SWAPPER" -> new SwapperCard(f[1], f[2], rarity);
                case "ENERGYSTEAL" -> new EnergyStealCard(f[1], f[2], rarity, positive(f[4]));
                case "CONFUSION" -> new ConfusionCard(f[1], f[2], rarity, positive(f[4]));
                case "STARTOVER" -> {
                    require(Set.of("true", "false").contains(f[4]), "Expected true or false");
                    yield new StartOverCard(f[1], f[2], rarity, Boolean.parseBoolean(f[4]));
                }
                default -> throw new IllegalArgumentException("Unknown card type");
            };
        });
        // Bound memory before expanding untrusted rarity counts into a draw pile.
        if (cards.stream().mapToLong(Card::getRarity).sum() > 100_000)
            throw new InvalidCSVFormat("cards.csv exceeds 100000 draws", "");
        return cards;
    }

    static List<Monster> monsters(BufferedReader input) throws IOException {
        List<Monster> roster = rows(input, "monsters.csv", 1, f -> {
            require(f.length == 5, "Expected five monster fields");
            Role role = Role.valueOf(f[3]);
            int energy = Integer.parseInt(f[4]);
            return switch (f[0]) {
                case "DASHER" -> new Dasher(f[1], f[2], role, energy);
                case "DYNAMO" -> new Dynamo(f[1], f[2], role, energy);
                case "MULTITASKER" -> new MultiTasker(f[1], f[2], role, energy);
                case "SCHEMER" -> new Schemer(f[1], f[2], role, energy);
                default -> throw new IllegalArgumentException("Unknown monster class");
            };
        });
        if (roster.size() != MONSTER_CELL_INDICES.size() + 2 ||
                roster.stream().map(Monster::getRole).distinct().count() != Role.values().length)
            throw new InvalidCSVFormat("monsters.csv needs eight monsters across both roles", "");
        return roster;
    }

    static List<Cell> cells(BufferedReader input) throws IOException {
        int[] count = new int[3];
        List<Cell> tiles = rows(input, "cells.csv", 0, f -> {
            if (f.length == 3) {
                count[0]++;
                return new DoorCell(f[0], Role.valueOf(f[1]), positive(f[2]));
            }
            require(f.length == 2, "Expected a door or transport");
            int delta = Integer.parseInt(f[1]);
            require(delta != 0, "Zero transport");
            List<Integer> sites = delta > 0 ? CONVEYOR_CELL_INDICES : SOCK_CELL_INDICES;
            int next = count[delta > 0 ? 1 : 2]++;
            require(next < sites.size(), "Too many transports");
            long end = sites.get(next) + (long) delta;
            require(end >= 0 && end < BOARD_SIZE, "Transport leaves board");
            return delta > 0 ? new ConveyorBelt(f[0], delta) : new ContaminationSock(f[0], delta);
        });
        if (count[0] != BOARD_SIZE / 2 || count[1] != CONVEYOR_CELL_INDICES.size()
                || count[2] != SOCK_CELL_INDICES.size())
            throw new InvalidCSVFormat("cells.csv needs 50 doors, five belts and five socks", "");
        return tiles;
    }
}
