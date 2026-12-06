package aoc2026.dec06;

import framework.AOCParent;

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
