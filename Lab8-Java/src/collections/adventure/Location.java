package collections.adventure;

import java.util.*;

public record Location(String description, Map<String, String> nextPlaces) {
    public Location {
        Objects.requireNonNull(description);
        nextPlaces = Collections.unmodifiableMap(new HashMap<>(nextPlaces));
    }
}
