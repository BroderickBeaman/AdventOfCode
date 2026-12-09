package aoc2026.dec09;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Direction;
import framework.utils.Grid;

import java.util.HashSet;
import java.util.Set;

public class Dec09 extends AOCParent {

    private Grid<Trace> grid;

    @Override
    public void loadInput() {
        grid = InputLoader.loadGrid();
    }

    @Override
    public void part1() {
        boolean solvedAny = false;
        do {
            solvedAny = solvePass(grid);
        } while (solvedAny);
        printSolution(gridCost(grid));
    }

    @Override
    public void part2() {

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
                    continue;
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
