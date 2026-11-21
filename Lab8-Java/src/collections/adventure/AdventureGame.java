package collections.adventure;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class AdventureGame {
    private final HashMap<String, Location> locations = new HashMap<>();
    public AdventureGame(Path file) throws IOException {
        for (String raw : Files.readAllLines(file)) {
            if (raw.isBlank()) continue;
            String[] fields = raw.strip().split("\\s*,\\s*");
            HashMap<String, String> exits = new HashMap<>();
            for (int i = 2; i < fields.length; i++) {
                String[] exit = fields[i].split(":", 2);
                if (exit.length != 2) throw new IllegalArgumentException("Invalid exit: " + fields[i]);
                exits.put(exit[0].strip().toUpperCase(Locale.ROOT), exit[1].strip());
            }
            locations.put(fields[0], new Location(fields[1], exits));
        }
        if (!locations.containsKey("road")) throw new IllegalArgumentException("Starting road is missing");
        for (Location location : locations.values())
            for (String target : location.nextPlaces().values())
                if (!locations.containsKey(target)) throw new IllegalArgumentException("Missing location: " + target);
    }
    public Map<String, Location> getLocations() { return Collections.unmodifiableMap(locations); }
    public void play(Scanner input, PrintStream output) {
        String current = "road";
        while (true) {
            Location location = locations.get(current);
            output.println("You are " + location.description() + ".");
            output.println("Exits: " + new TreeSet<>(location.nextPlaces().keySet()) + " (Q to quit)");
            if (!input.hasNextLine()) break;
            String direction = input.nextLine().strip().toUpperCase(Locale.ROOT);
            direction = switch (direction) {
                case "NORTH" -> "N"; case "SOUTH" -> "S"; case "EAST" -> "E";
                case "WEST" -> "W"; case "QUIT" -> "Q"; default -> direction;
            };
            if (direction.equals("Q")) break;
            String next = location.nextPlaces().get(direction);
            if (next == null) output.println("You cannot go that way.");
            else current = next;
        }
        output.println("Goodbye!");
    }
}
