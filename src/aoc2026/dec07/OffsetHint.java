package aoc2026.dec07;

import framework.utils.Coordinate;

import java.util.Map;

public class OffsetHint extends Hint {

    private final Coordinate offset;
    private final String other;

    public OffsetHint(String key, Coordinate offset, String other) {
        super(key);
        this.offset = offset;
        this.other = other;
    }

    @Override
    Coordinate solve(Map<String, Hint> hints, Map<String, Coordinate> computedValues) {
        if (computedValues.containsKey(getKey())) {
            return computedValues.get(getKey());
        }

        Coordinate otherCoordinate = computedValues.containsKey(other) ?
                computedValues.get(other) :
                hints.get(other).solve(hints, computedValues);

        Coordinate thisCoordinate = otherCoordinate.addCoordinate(offset);
        computedValues.put(getKey(), thisCoordinate);
        return thisCoordinate;
    }

    public Coordinate getOffset() {
        return offset;
    }

    public String getOther() {
        return other;
    }
}
