package aoc2026.dec07;

import framework.utils.Coordinate;

import java.util.Map;

public class LocationHint extends Hint {

    private final Coordinate location;

    public LocationHint(String key, Coordinate location) {
        super(key);
        this.location = location;
    }

    @Override
    public Coordinate solve(Map<String, Hint> hints, Map<String, Coordinate> computedValues) {
        return location;
    }

    public Coordinate getLocation() {
        return location;
    }
}
