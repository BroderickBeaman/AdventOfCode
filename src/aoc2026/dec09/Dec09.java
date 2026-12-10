package aoc2026.dec09;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Direction;
import framework.utils.Grid;

import java.util.*;

public class Dec09 extends AOCParent {

    private Grid<Trace> grid;
    private long fullLoopSize;

    @Override
    public void loadInput() {
        grid = InputLoader.loadGrid();
    }

    @Override
    public void part1() {
        Grid<Trace> gridP1 = new Grid<>(Trace.class, grid);
        solve(gridP1);
        printSolution(gridCost(gridP1));
    }

    @Override
    public void part2() {
        Grid<Trace> gridP2 = new Grid<>(Trace.class, grid);
        fullLoopSize = gridP2.findAllMatchingValue(trace -> !trace.equals(Trace.OBSTRUCTION)).size();

        // Initial solve
        solve(gridP2);
        Deque<Grid<Trace>> stack = new ArrayDeque<>();
        stack.push(new Grid<>(Trace.class, gridP2));
        long solution = 0;
        while (!stack.isEmpty()) {
            Grid<Trace> currentGrid = stack.pop();
            try {
                solve(currentGrid);
                boolean solved = detectLoop(currentGrid);
                if (solved) {
                    solution = gridCost(currentGrid);
                    break;
                }
            } catch (IllegalStateException e) {
                // This branch is no good.
                continue;
            }

            Coordinate testLocation = currentGrid.findValue(Trace.DAMAGED);
            Set<Direction> canConnect = canConnect(currentGrid, testLocation);

            if (canConnect.size() < 2) {
                // This branch is no good. Orphaned empty node.
                continue;
            }

            Set<Direction> mustConnect = mustConnect(currentGrid, testLocation);

            Set<Trace> possibleValues = new HashSet<>();
            if (mustConnect.size() == 2) {
                possibleValues.add(Trace.fromSetOfDirections(mustConnect));
            } else if (mustConnect.size() == 1) {
                Direction mustDirection = mustConnect.stream().findFirst().get();
                for (Direction canDirection : canConnect) {
                    if (canDirection.equals(mustDirection)) {
                        continue;
                    }
                    possibleValues.add(Trace.fromSetOfDirections(Set.of(mustDirection, canDirection)));
                }
            } else {
                List<Direction> directions = new ArrayList<>(canConnect);

                for (int i = 0; i < directions.size() - 1; i++) {
                    for (int j = i + 1; j < directions.size(); j++) {
                        possibleValues.add(Trace.fromSetOfDirections(Set.of(directions.get(i), directions.get(j))));
                    }
                }
            }

            for (Trace possibleValue : possibleValues) {
                Grid<Trace> nextGrid = new Grid<>(Trace.class, currentGrid);
                nextGrid.set(possibleValue, testLocation);
                stack.push(nextGrid);
            }
        }
        printSolution(solution);
    }

    private void solve(Grid<Trace> grid) {
        boolean solvedAny;
        do {
            solvedAny = solvePass(grid);
        } while (solvedAny);
    }

    private boolean solvePass(Grid<Trace> grid) {
        boolean solvedAny = false;
        for (int row = 0; row < grid.rows(); row++) {
            for (int col = 0; col < grid.cols(); col++) {
                Coordinate location = new Coordinate(row, col);
                Trace trace = grid.get(location);
                if (!trace.equals(Trace.DAMAGED)) {
                    continue;
                }

                Set<Direction> canConnect = canConnect(grid, location);
                Set<Direction> mustConnect = mustConnect(grid, location);

                // Easy case. We can't make T-junctions so if two Traces point to this they must connect
                if (mustConnect.size() == 2) {
                    grid.set(Trace.fromSetOfDirections(mustConnect), location);
                    solvedAny = true;
                    continue;
                }

                // Other easy case. We don't have to connect any, but there are exactly two possible other connections
                // so connect them
                if (mustConnect.isEmpty() && canConnect.size() == 2) {
                    grid.set(Trace.fromSetOfDirections(canConnect), location);
                    solvedAny = true;
                    continue;
                }

                // The only other possibility we can solve this pass is where there is a single mustConnect and
                // only one other separate value in canConnect
                if (mustConnect.size() == 1 && canConnect.size() == 2) {
                    grid.set(Trace.fromSetOfDirections(canConnect), location);
                    solvedAny = true;
                }
            }
        }
        return solvedAny;
    }

    private Set<Direction> canConnect(Grid<Trace> grid, Coordinate location) {
        Set<Direction> canConnect = new HashSet<>();
        for (Direction direction : Direction.values()) {
            Coordinate inDirection = location.addDirection(direction);
            if (!grid.isInBounds(inDirection)) {
                continue;
            }
            Trace mightConnect = grid.get(inDirection);
            if (mightConnect.equals(Trace.DAMAGED)) {
                canConnect.add(direction);
                continue;
            }
            if (mightConnect.getConnects().contains(direction.opposite())) {
                canConnect.add(direction);
            }
        }
        if (canConnect.size() < 2) {
            throw new IllegalStateException("Every node must connect to two other nodes. Something went wrong");
        }
        return canConnect;
    }

    private Set<Direction> mustConnect(Grid<Trace> grid, Coordinate location) {
        Set<Direction> mustConnect = new HashSet<>();
        for (Direction direction : Direction.values()) {
            Coordinate inDirection = location.addDirection(direction);
            if (!grid.isInBounds(inDirection)) {
                continue;
            }
            Trace mightConnect = grid.get(inDirection);
            if (mightConnect.equals(Trace.DAMAGED) || mightConnect.equals(Trace.OBSTRUCTION)) {
                continue;
            }
            if (mightConnect.getConnects().contains(direction.opposite())) {
                mustConnect.add(direction);
            }
        }
        if (mustConnect.size() > 2) {
            throw new IllegalStateException("We can't have T-shaped junctions, something went wrong");
        }
        return mustConnect;
    }

    /**
     * True if puzzle solved, false if not. Illegal state exception if loop detected smaller than fullLoopSize
     */
    private boolean detectLoop(Grid<Trace> grid) {
        List<Coordinate> possibleLoopLocations = grid.findAllMatchingValue(trace ->
                !trace.equals(Trace.OBSTRUCTION) && !trace.equals(Trace.DAMAGED));

        Set<Coordinate> overallVisited = new HashSet<>();
        for (Coordinate location : possibleLoopLocations) {
            if (overallVisited.contains(location)) {
                continue;
            }
            overallVisited.add(location);
            Set<Direction> connected = mustConnect(grid, location);
            // Loop incomplete
            if (connected.size() < 2) {
                continue;
            }
            Set<Coordinate> thisLoop = new HashSet<>();
            thisLoop.add(location);
            // Pick any direction to traverse the loop
            location = location.addDirection(connected.stream().findFirst().get());
            while (true) {
                overallVisited.add(location);
                thisLoop.add(location);
                connected = mustConnect(grid, location);
                // Loop incomplete
                if (connected.size() < 2) {
                    break;
                }

                Coordinate finalLocation = location;
                Optional<Direction> next = connected.stream().filter(direction ->
                        !thisLoop.contains(finalLocation.addDirection(direction))
                ).findFirst();

                // Loop detected
                if (next.isEmpty()) {
                    if (thisLoop.size() == fullLoopSize) {
                        return true;
                    } else {
                        throw new IllegalStateException("Found a loop that is smaller than the whole grid.");
                    }
                }

                location = location.addDirection(next.get());
            }
        }
        return false;
    }

    public long gridCost(Grid<Trace> grid) {
        long cost = 0;
        for (int row = 0; row < grid.rows(); row++) {
            for (int col = 0; col < grid.cols(); col++) {
                long positionFactor = 1 + row + (1000L * col);
                cost += grid.get(row, col).getBaseCost() * positionFactor;
            }
        }
        return cost;
    }
}
