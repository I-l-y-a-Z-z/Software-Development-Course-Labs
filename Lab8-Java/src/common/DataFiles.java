package common;

import java.nio.file.Files;
import java.nio.file.Path;

/** Finds the tracked data when run from either the repository or module directory. */
public final class DataFiles {
    private DataFiles() { }
    public static Path find(String name) {
        for (Path dir = Path.of("").toAbsolutePath(); dir != null; dir = dir.getParent()) {
            for (Path candidate : new Path[]{dir.resolve("data").resolve(name),
                    dir.resolve("Lab8-Java/data").resolve(name)}) {
                if (Files.isRegularFile(candidate)) return candidate;
            }
        }
        throw new IllegalArgumentException("Cannot find Lab8-Java/data/" + name);
    }
}
