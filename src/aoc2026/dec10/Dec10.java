package aoc2026.dec10;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Direction;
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
        long solution = paths.stream().mapToLong(this::solvePathP1).reduce(1L, (a, b) -> a * b);
        printSolution(solution);
    }

    @Override
    public void part2() {
        long solution = paths.stream().mapToLong(this::solvePathP2).reduce(1L, (a, b) -> a * b);
        printSolution(solution);
    }

    private long solvePathP1(Grid<Path> path) {
        return path.findValues(Path.ROBOT).stream().mapToLong(r -> solvePathForRobotP1(path, r)).sum();
    }

    private long solvePathForRobotP1(Grid<Path> path, Coordinate robotLocation) {
        RobotStateP1 current = new RobotStateP1(robotLocation, 0);
        Queue<RobotStateP1> queue = new ArrayDeque<>();
        queue.offer(current);
        Set<Coordinate> seen = new HashSet<>();
        seen.add(robotLocation);
        while (!queue.isEmpty()) {
            current = queue.poll();
            if (path.get(current.location()).equals(Path.SHELTER)) {
                return current.steps();
            }
            for (Coordinate other : current.location().orthogonal()) {
                if (path.isInBounds(other) && !path.get(other).equals(Path.CRYSTAL) && !seen.contains(other)) {
                    seen.add(other);
                    queue.offer(new RobotStateP1(other, current.steps() + 1));
                }
            }
        }
        throw new IllegalStateException("Solution Not Found");
    }

    private long solvePathP2(Grid<Path> path) {
        List<Coordinate> robotLocations = path.findValues(Path.ROBOT);
        RobotStateP2 current = new RobotStateP2(robotLocations, 0);
        Queue<RobotStateP2> queue = new ArrayDeque<>();
        queue.offer(current);
        Set<List<Coordinate>> seen = new HashSet<>();
        seen.add(robotLocations);
        while (!queue.isEmpty()) {
            current = queue.poll();
            if (current.locations().stream().allMatch(location -> path.get(location).equals(Path.SHELTER))) {
                return current.steps();
            }
            for (List<Coordinate> newState : validNewRobotLocations(path, current.locations(), seen)) {
                seen.add(newState);
                queue.offer(new RobotStateP2(newState, current.steps() + 1));
            }
        }
        throw new IllegalStateException("Solution Not Found");
    }

    private List<List<Coordinate>> validNewRobotLocations(
            Grid<Path> path,
            List<Coordinate> robots,
            Set<List<Coordinate>> statesSeen
    ) {
        List<List<Coordinate>> newValidStates = new ArrayList<>();
        for (Direction direction : Direction.values()) {
            List<Coordinate> newRobotLocations = new ArrayList<>();
            for (Coordinate currentLocation : robots) {
                Coordinate newLocation = currentLocation.addDirection(direction);
                if (path.isInBounds(newLocation) && !path.get(newLocation).equals(Path.CRYSTAL)) {
                    newRobotLocations.add(newLocation);
                } else {
                    newRobotLocations.add(currentLocation);
                }
            }
            if (!statesSeen.contains(newRobotLocations)) {
                newValidStates.add(newRobotLocations);
            }
        }
        return newValidStates;
    }
}


























