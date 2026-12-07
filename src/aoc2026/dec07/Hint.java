package aoc2026.dec07;

import framework.utils.Coordinate;

import java.util.HashMap;
import java.util.Map;

public abstract class Hint {

    private final String key;

    public Hint(String key) {
        this.key = key;
    }

    public Coordinate solve(Map<String, Hint> hints) {
        return solve(hints, new HashMap<>());
    }

    abstract Coordinate solve(Map<String, Hint> hints, Map<String, Coordinate> computedValues);

    public String getKey() {
        return key;
    }

    public static Hint fromString(String in) {
        if (in.contains("from")) {
            String[] parts = in.split(" is ");
            String key = parts[0];
            parts = parts[1].split(" from ");
            String other = parts[1];
            parts = parts[0].split(",");
            Coordinate offset = new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
            return new OffsetHint(key, offset, other);
        }

        if (in.contains("between")) {
            String[] parts = in.split(" is between ");
            String key = parts[0];
            parts = parts[1].split(" and ");
            String left = parts[0];
            String right = parts[1];
            return new BetweenHint(key, left, right);
        }

        String parts[] = in.split(" is at ");
        String key = parts[0];
        parts = parts[1].split(",");
        Coordinate location = new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        return new LocationHint(key, location);
    }
}
