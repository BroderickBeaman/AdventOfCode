package aoc2026.dec06;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Grid;

import java.util.*;

public class Dec06 extends AOCParent {

    private Map<Integer, Set<Integer>> wireMap;

    @Override
    public void loadInput() {
        wireMap = InputLoader.loadWireMap();
    }

    @Override
    public void part1() {
        Set<Integer> corners = findCorners();
        for (Map.Entry<Integer, Set<Integer>> node : wireMap.entrySet()) {
            if (node.getValue().size() != 4) {
                continue;
            }
            boolean isCentre = true;
            int distanceToCorner = 0;
            for (Integer corner : corners) {
                int newDistance = distanceToCorner(corner, node.getKey());
                if (distanceToCorner == 0) {
                    distanceToCorner = newDistance;
                }
                if (distanceToCorner != newDistance) {
                    isCentre = false;
                    break;
                }
            }
            if (isCentre) {
                printSolution(node.getKey());
                return;
            }
        }

        throw new RuntimeException("Couldn't find centre");
    }

    @Override
    public void part2() {
        Grid<Integer> integerGrid = fillGrid();

        // Find Grid Rotation and Mirror
        Coordinate expectedOne = new Coordinate(47, 30);
        Coordinate expectedTwo = new Coordinate(29, 59);
        Coordinate expectedOneToTwo = expectedOne.orthogonalDistance(expectedTwo);
        boolean foundRotation = false;
        for (int i = 0; i < 4; i++) {
            Coordinate actualOneToTwo = integerGrid.distanceBetweenValues(1, 2);
            if (actualOneToTwo.equals(expectedOneToTwo)) {
                foundRotation = true;
                break;
            }
            actualOneToTwo = integerGrid.distanceBetweenValues(1, 2);
            integerGrid = integerGrid.mirror();
            if (actualOneToTwo.equals(expectedOneToTwo)) {
                foundRotation = true;
                break;
            }
            integerGrid = integerGrid.mirror().rotateClockwise();
        }

        if (!foundRotation) {
            throw new RuntimeException("Couldn't find a valid rotation / mirroring");
        }

        Coordinate oneTo2026 = integerGrid.distanceBetweenValues(1, 2026);
        printSolution(expectedOne.addCoordinate(oneTo2026));
    }

    private Grid<Integer> fillGrid() {
        List<Integer> corners = new ArrayList<>(findCorners());
        Integer corner = corners.getFirst();
        Map<Integer, Coordinate> lightCoordinates = new HashMap<>();
        Queue<NodePt2> queue = new ArrayDeque<>();

        lightCoordinates.put(corner, new Coordinate(0,0));
        List<Integer> connectedToCorner = new ArrayList<>(wireMap.get(corner));
        Integer next = connectedToCorner.getFirst();
        Integer down = connectedToCorner.get(1);
        Coordinate downCoordinate = new Coordinate(1, 0);
        lightCoordinates.put(down, downCoordinate);
        queue.offer(new NodePt2(down, downCoordinate));

        Integer currentCol = 1;
        while (true) {
            lightCoordinates.put(next, new Coordinate(0, currentCol));
            downCoordinate = new Coordinate(1, currentCol);
            if (corners.contains(next)) {
                down = wireMap.get(next).stream()
                        .filter(node -> !lightCoordinates.containsKey(node))
                        .findFirst()
                        .get();
                lightCoordinates.put(down, downCoordinate);
                queue.offer(new NodePt2(down, downCoordinate));
                break;
            }

            List<Integer> unseenConnected = wireMap.get(next).stream()
                    .filter(node -> !lightCoordinates.containsKey(node))
                    .sorted((one, other) -> Integer.compare(wireMap.get(one).size(), wireMap.get(other).size()))
                    .toList();

            next = unseenConnected.getFirst();
            down = unseenConnected.get(1);
            lightCoordinates.put(down, downCoordinate);
            queue.offer(new NodePt2(down, downCoordinate));
            currentCol++;
        }

        while (!queue.isEmpty()) {
            NodePt2 currentNode = queue.poll();
            Optional<Integer> optionalDown = wireMap.get(currentNode.value()).stream()
                    .filter(node -> !lightCoordinates.containsKey(node))
                    .findFirst();
            if (optionalDown.isEmpty()) {
                break;
            }
            downCoordinate = new Coordinate(currentNode.position().row() + 1, currentNode.position().col());
            lightCoordinates.put(optionalDown.get(), downCoordinate);
            queue.offer(new NodePt2(optionalDown.get(), downCoordinate));
        }

        Grid<Integer> integerGrid = new Grid<>(Integer.class, 41, 41);
        for (Map.Entry<Integer, Coordinate> position : lightCoordinates.entrySet()) {
            integerGrid.set(position.getKey(), position.getValue());
        }
        return integerGrid;
    }

    private Set<Integer> findCorners() {
        Set<Integer> corners = new HashSet<>();
        for (Map.Entry<Integer, Set<Integer>> entry : wireMap.entrySet()) {
            if (entry.getValue().size() == 2) {
                corners.add(entry.getKey());
            }
        }
        return corners;
    }

    private int distanceToCorner(final int target, final int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Node> queue = new ArrayDeque<>();
        visited.add(start);
        queue.offer(new Node(start, 0));
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            for (Integer connected : wireMap.get(node.location())) {
                if (connected.equals(target)) {
                    return node.distance() + 1;
                }
                if (!visited.contains(connected)) {
                    visited.add(connected);
                    queue.add(new Node(connected, node.distance() + 1));
                }
            }
        }
        throw new RuntimeException("Can't find corner");
    }
}
