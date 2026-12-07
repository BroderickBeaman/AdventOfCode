package aoc2026.dec07;

import framework.AOCParent;
import framework.utils.Coordinate;

import java.util.*;

public class Dec07 extends AOCParent {

    private Map<String, Hint> hintMap;
    private List<Hint> hints;

    @Override
    public void loadInput() {
        hintMap = InputLoader.loadHintMap();
        hints = InputLoader.loadHintList();
    }

    @Override
    public void part1() {
        printSolution(hintMap.get("SHOVEL").solve(hintMap));
    }

    @Override
    public void part2() {
        Map<String, Coordinate> computedValues = new HashMap<>();
        Queue<Hint> solveQueue = new ArrayDeque<>();
        for (Hint hint : hints) {
            solveQueue.offer(hint);
        }

        final String SOLVE_FOR = "X";

        while (!computedValues.containsKey(SOLVE_FOR)) {
            Hint hint = solveQueue.poll();

            if (hint instanceof LocationHint locationHint) {
                computedValues.computeIfAbsent(locationHint.getKey(), k -> locationHint.getLocation());
                continue;
            }

            if (hint instanceof OffsetHint offsetHint) {
                String key = offsetHint.getKey();
                String other = offsetHint.getOther();
                if (computedValues.containsKey(key) && computedValues.containsKey(other)) {
                    // Nothing more to gain from this hint
                    continue;
                }

                // We contain the value for other but not the key. Solve as normal and then remove from queue.
                // If we contain the value for key but not for other, we should still be able to solve for other.
                // Else we requeue as we can't solve currently
                if (computedValues.containsKey(other) && !computedValues.containsKey(key)) {
                    Coordinate offset = offsetHint.getOffset();
                    Coordinate otherLocation = computedValues.get(other);
                    Coordinate thisLocation = otherLocation.addCoordinate(offset);
                    computedValues.put(key, thisLocation);
                    continue;
                } else if (!computedValues.containsKey(other) && computedValues.containsKey(key)) {
                    Coordinate offset = offsetHint.getOffset().reverse();
                    Coordinate otherLocation = computedValues.get(key).addCoordinate(offset);
                    computedValues.put(other, otherLocation);
                    continue;
                } else {
                    solveQueue.offer(offsetHint);
                    continue;
                }
            }

            if (hint instanceof BetweenHint betweenHint) {
                String key = betweenHint.getKey();
                String left = betweenHint.getLeft();
                String right = betweenHint.getRight();
                if (computedValues.containsKey(key)
                        && computedValues.containsKey(left)
                        && computedValues.containsKey(right))
                {
                    // Nothing left to gain from this hint
                    continue;
                }

                // If we have left and right but not other, solve as normal
                // If we have key and left, solve for right
                // If we have key and right, solve for left
                // Else, not enough information yet, requeue the hint
                if (computedValues.containsKey(left)
                        && computedValues.containsKey(right)
                        && !computedValues.containsKey(key))
                {
                    Coordinate leftLocation = computedValues.get(left);
                    Coordinate rightLocation = computedValues.get(right);
                    Coordinate thisLocation = new Coordinate(
                            (leftLocation.row() + rightLocation.row()) / 2,
                            (leftLocation.col() + rightLocation.col()) / 2
                    );
                    computedValues.put(key, thisLocation);
                } else if (computedValues.containsKey(key)
                        && computedValues.containsKey(left)
                        && !computedValues.containsKey(right))
                {
                    Coordinate keyLocation = computedValues.get(key);
                    Coordinate leftLocation = computedValues.get(left);
                    Coordinate rightLocation = new Coordinate(
                            (2 * keyLocation.row()) - leftLocation.row(),
                            (2 * keyLocation.col()) - leftLocation.col()
                    );
                    computedValues.put(right, rightLocation);

                } else if (computedValues.containsKey(key)
                        && computedValues.containsKey(right)
                        && !computedValues.containsKey(left))
                {
                    Coordinate keyLocation = computedValues.get(key);
                    Coordinate rightLocation = computedValues.get(right);
                    Coordinate leftLocation = new Coordinate(
                            (2 * keyLocation.row()) - rightLocation.row(),
                            (2 * keyLocation.col()) - rightLocation.col()
                    );
                    computedValues.put(left, leftLocation);
                } else {
                    solveQueue.offer(betweenHint);
                }
            }
        }

        printSolution(computedValues.get(SOLVE_FOR));
    }
}
