package aoc2026.dec07;

import framework.utils.Coordinate;

import java.util.Map;

public class BetweenHint extends Hint {

    private final String left;
    private final String right;

    public BetweenHint(String key, String left, String right) {
        super(key);
        this.left = left;
        this.right = right;
    }

    @Override
    Coordinate solve(Map<String, Hint> hints, Map<String, Coordinate> computedValues) {
        if (computedValues.containsKey(getKey())) {
            return computedValues.get(getKey());
        }
        try {

            Coordinate leftLocation = computedValues.containsKey(left) ?
                    computedValues.get(left) :
                    hints.get(left).solve(hints, computedValues);
            Coordinate rightLocation = computedValues.containsKey(right) ?
                    computedValues.get(right) :
                    hints.get(right).solve(hints, computedValues);

            Coordinate thisCoordinate = new Coordinate(
                    (leftLocation.row() + rightLocation.row()) / 2,
                    (leftLocation.col() + rightLocation.col()) / 2
            );
            computedValues.put(getKey(), thisCoordinate);
            return thisCoordinate;
        } catch (Exception e) {
            System.out.println("uh oh");
        }
        return null;
    }

    public String getLeft() {

        return left;
    }

    public String getRight() {
        return right;
    }
}
