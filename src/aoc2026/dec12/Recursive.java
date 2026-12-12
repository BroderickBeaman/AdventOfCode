package aoc2026.dec12;

import framework.utils.Coordinate;
import framework.utils.Direction;
import framework.utils.Grid;

import java.util.*;
import java.util.stream.Collectors;

public class Recursive extends Grid<Character> {
    public Recursive(Class<? extends Character> clazz, Integer rows, Integer cols) {
        super(clazz, rows, cols);
    }

    public Map<Through, Long> distancesThrough(Map<Character, Map<Through, Long>> currentDistances) {
        Map<Set<Node>, Long> edgeMap = loadEdgeMap(currentDistances);
        final Node north = new Node(new Coordinate(0, cols() / 2), Direction.N);
        final Node west = new Node(new Coordinate(rows() / 2, 0), Direction.W);
        final Node south = new Node(new Coordinate(rows() - 1, cols() / 2), Direction.S);
        final Node east = new Node(new Coordinate(rows() / 2, cols() - 1), Direction.E);

        Map<Through, Long> distanceMap = new HashMap<>();
        distanceMap.put(Through.NW, solve(north, west, edgeMap));
        distanceMap.put(Through.NS, solve(north, south, edgeMap));
        distanceMap.put(Through.NE, solve(north, east, edgeMap));
        distanceMap.put(Through.SE, solve(south, east, edgeMap));
        distanceMap.put(Through.SW, solve(south, west, edgeMap));
        distanceMap.put(Through.EW, solve(east, west, edgeMap));

        return distanceMap;
    }

    private Map<Set<Node>, Long> loadEdgeMap(Map<Character, Map<Through, Long>> currentDistances) {
        Map<Set<Node>, Long> edgeMap = new HashMap<>();
        // Populate through location edges
        for (int row = 0; row < rows(); row++) {
            for (int col = 0; col < cols(); col++) {
                Coordinate location = new Coordinate(row, col);
                Character roomId = get(location);
                Map<Through, Long> currentRoomDistances = currentDistances.get(roomId);

                Long val = currentRoomDistances.get(Through.NW);
                if (val != null) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.N),
                            new Node(location, Direction.W)
                    ), val);
                }

                val = currentRoomDistances.get(Through.NS);
                if (val != null) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.N),
                            new Node(location, Direction.S)
                    ), val);
                }

                val = currentRoomDistances.get(Through.NE);
                if (val != null) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.N),
                            new Node(location, Direction.E)
                    ), val);
                }

                val = currentRoomDistances.get(Through.SE);
                if (val != null) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.S),
                            new Node(location, Direction.E)
                    ), val);
                }

                val = currentRoomDistances.get(Through.SW);
                if (val != null) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.S),
                            new Node(location, Direction.W)
                    ), val);
                }

                val = currentRoomDistances.get(Through.EW);
                if (val != null) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.E),
                            new Node(location, Direction.W)
                    ), val);
                }
            }
        }

        // Populate between location edges
        for (int row = 0; row < rows(); row++) {
            for (int col = 0; col < cols(); col++) {
                Coordinate location = new Coordinate(row, col);

                Coordinate east = location.addDirection(Direction.E);
                if (isInBounds(east)) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.E),
                            new Node(east, Direction.W)
                    ), 1L);
                }

                Coordinate south = location.addDirection(Direction.S);
                if (isInBounds(south)) {
                    edgeMap.put(Set.of(
                            new Node(location, Direction.S),
                            new Node(south, Direction.N)
                    ), 1L);
                }
            }
        }

        return edgeMap;
    }

    private Set<Node> adjacent(Node node, Map<Set<Node>, Long> edgeMap) {
        return edgeMap.keySet().stream()
                .filter(edge -> edge.contains(node))
                .map(edge -> edge.stream().filter(n -> !n.equals(node)).findAny().get())
                .collect(Collectors.toSet());
    }

    private Long solve(Node source, Node target, Map<Set<Node>, Long> edgeMap) {
        PriorityQueue<HeapState> minHeap = new PriorityQueue<>();
        Map<Node, Long> seen = new HashMap<>();
        minHeap.add(new HeapState(source, 0L));
        while (!minHeap.isEmpty()) {
            HeapState current = minHeap.poll();
            if (current.node.equals(target)) {
                return current.steps;
            }

            for (Node adjacent : adjacent(current.node, edgeMap)) {
                Set<Node> edge = Set.of(current.node, adjacent);
                Long newDistance = current.steps + edgeMap.get(edge);
                if (!seen.containsKey(adjacent) || seen.get(adjacent) > newDistance) {
                    seen.put(adjacent, newDistance);
                    minHeap.add(new HeapState(adjacent, newDistance));
                }
            }
        }
        return null;
    }

    private record HeapState (Node node, Long steps) implements Comparable<HeapState> {

        @Override
        public int compareTo(HeapState o) {
            return Long.compare(this.steps, o.steps);
        }
    }










}
