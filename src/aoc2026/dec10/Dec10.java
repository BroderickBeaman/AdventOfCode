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
        RobotState current = new RobotState(robotLocation, 0);
        Queue<RobotState> queue = new ArrayDeque<>();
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
                    queue.offer(new RobotState(other, current.steps() + 1));
                }
            }
        }
        throw new IllegalStateException("Solution Not Found");
    }

    private long solvePathP2(Grid<Path> path) {
        List<Coordinate> robotLocations = path.findValues(Path.ROBOT);
        final Grid<Long> heuristicMap = populateHeuristicMap(path);
        PriorityQueue<HeuristicGuess> minHeap = new PriorityQueue<>();
        long heuristicScore = heuristicScore(heuristicMap, robotLocations, 0);
        HeuristicGuess guess = new HeuristicGuess(robotLocations, 0, heuristicScore);
        minHeap.add(guess);
        Map<List<Coordinate>, Long> seen = new HashMap<>();
        seen.put(robotLocations, 0L);
        while (!minHeap.isEmpty()) {
            guess = minHeap.poll();
            if (guess.robots().stream().allMatch(location -> path.get(location).equals(Path.SHELTER))) {
                return guess.steps();
            }
            for (List<Coordinate> newState : validNewRobotLocations(path, guess.robots(), seen, guess.steps() + 1)) {
                seen.put(newState, guess.steps() + 1);
                heuristicScore = heuristicScore(heuristicMap, newState, guess.steps() + 1);
                minHeap.add(new HeuristicGuess(newState, guess.steps() + 1,  heuristicScore));
            }
        }
        throw new IllegalStateException("Solution Not Found");
    }

    private List<List<Coordinate>> validNewRobotLocations(
            Grid<Path> path,
            List<Coordinate> robots,
            Map<List<Coordinate>, Long> statesSeen,
            Long steps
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
            if (!statesSeen.containsKey(newRobotLocations) || statesSeen.get(newRobotLocations) > steps) {
                newValidStates.add(newRobotLocations);
            }
        }
        return newValidStates;
    }

    private Grid<Long> populateHeuristicMap(Grid<Path> path) {
        Grid<Long> heuristicMap = new Grid<>(Long.class, path.rows(), path.cols());
        List<Coordinate> shelters = path.findValues(Path.SHELTER);
        for (Coordinate shelter : shelters) {
            Queue<RobotState> queue = new ArrayDeque<>();
            Set<Coordinate> seen = new HashSet<>();
            queue.offer(new RobotState(shelter, 0L));
            seen.add(shelter);
            while (!queue.isEmpty()) {
                RobotState current = queue.poll();
                heuristicMap.set(current.steps(), current.location());
                for (Coordinate adjacent : current.location().orthogonal()) {
                    if (path.isInBounds(adjacent) && !path.get(adjacent).equals(Path.CRYSTAL) && !seen.contains(adjacent)) {
                        seen.add(adjacent);
                        queue.offer(new RobotState(adjacent, current.steps() + 1));
                    }
                }
            }
        }
        return heuristicMap;
    }

    private long heuristicScore(Grid<Long> heuristicMap, List<Coordinate> robots, long steps) {
        long furthestRobotDistance = robots.stream().mapToLong(heuristicMap::get).max().getAsLong();
        return furthestRobotDistance + steps;
    }
}
