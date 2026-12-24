package task6;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record ElementType(String tag, List<String> cssClasses) {
    private static final Map<String, ElementType> CACHE = new HashMap<>();

    public static ElementType of(String tag) {
        return CACHE.computeIfAbsent(tag, t -> new ElementType(t, List.of("book")));
    }

    public static int count() { return CACHE.size(); }
}