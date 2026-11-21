package collections.setoperations;

import common.DataFiles;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public final class TaskData {
    private TaskData() { }
    public static Set<Task> getTasks(String name) throws IOException {
        return getTasks(DataFiles.find("SetsOperationsData.csv"), name);
    }
    public static Set<Task> getTasks(Path file, String name) throws IOException {
        String requested = Set.of("ann", "bob", "carol").contains(name.toLowerCase(Locale.ROOT)) ? name : "all";
        String owner = "all";
        Set<Task> tasks = new TreeSet<>();
        for (String raw : Files.readAllLines(file)) {
            String line = raw.strip();
            if (line.isEmpty()) continue;
            if (!line.contains(",")) {
                owner = line.startsWith("All") ? "all" : line.substring(0, line.indexOf("'"));
                continue;
            }
            if (!owner.equalsIgnoreCase(requested)) continue;
            String[] fields = line.split("\\s*,\\s*");
            Task.Status status = owner.equals("all") ? Task.Status.NOT_YET_ASSIGNED
                    : fields.length > 3 && fields[3].equalsIgnoreCase("In Progress")
                    ? Task.Status.IN_PROGRESS : Task.Status.ASSIGNED;
            tasks.add(new Task(owner.equals("all") ? "" : owner, fields[0], fields[1], status,
                    Task.Priority.valueOf(fields[2].toUpperCase(Locale.ROOT))));
        }
        return tasks;
    }
}
