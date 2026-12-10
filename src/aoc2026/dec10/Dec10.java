package aoc2026.dec10;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Grid;

import java.util.*;

public class Dec10 extends AOCParent {

    private List<Grid<Path>> paths;

    @Override
    public void loadInput() {
        paths = InputLoader.loadPaths();
    }

    @Override
    public void part1() {
        long solution = paths.stream().mapToLong(this::solvePath).reduce(1L, (a, b) -> a * b);
        printSolution(solution);
    }

    @Override
    public void part2() {

    }

    private long solvePath(Grid<Path> path) {
        return path.findValues(Path.ROBOT).stream().mapToLong(r -> solvePathForRobot(path, r)).sum();
    }

    private long solvePathForRobot(Grid<Path> path, Coordinate robotLocation) {
        RobotState current = new RobotState(robotLocation, 0);
        Queue<RobotState> queue = new ArrayDeque<>();
        queue.offer(current);
        Set<Coordinate> seen = new HashSet<>();
        seen.add(robotLocation);
        while(!queue.isEmpty()) {
            current = queue.poll();
            if (path.get(current.location()).equals(Path.SHELTER)) {
                return current.steps();
            }
            for (Coordinate other : current.location().orthogonal()) {
                if (path.isInBounds(other) && !path.get(other).equals(Path.CRYSTAL) && !seen.contains(other)) {
                    seen.add(other);
                    queue.offer(new RobotState(other, current.steps() + 1));
                }
            }
        }
        throw new IllegalStateException("Solution Not Found");
    }
}
