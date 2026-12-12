package aoc2026.dec12;

import framework.utils.Coordinate;
import framework.utils.Grid;

import java.util.*;

public class Mundane extends Grid<Path> {
    public Mundane(Class<? extends Path> clazz, Integer rows, Integer cols) {
        super(clazz, rows, cols);
    }
    public Map<Through, Long> distancesThrough() {
        final Coordinate north = new Coordinate(0, cols() / 2);
        final Coordinate west = new Coordinate(rows() / 2, 0);
        final Coordinate south = new Coordinate(rows() - 1, cols() / 2);
        final Coordinate east = new Coordinate(rows() / 2, cols() - 1);

        if (get(north) != Path.EMPTY || get(west) != Path.EMPTY || get(south) != Path.EMPTY) {
            throw new IllegalStateException("Made a mistake calculating grid edges");
        }

        Map<Through, Long> distanceMap = new HashMap<>();
        distanceMap.put(Through.NW, solve(north, west));
        distanceMap.put(Through.NS, solve(north, south));
        distanceMap.put(Through.NE, solve(north, east));
        distanceMap.put(Through.SE, solve(south, east));
        distanceMap.put(Through.SW, solve(south, west));
        distanceMap.put(Through.EW, solve(east, west));

        return distanceMap;
    }

    private Long solve(Coordinate source, Coordinate target) {
        Queue<QueueState> queue = new ArrayDeque<>();
        Set<Coordinate> seen = new HashSet<>();
        queue.offer(new QueueState(source, 0));
        while (!queue.isEmpty()) {
            QueueState current = queue.poll();
            if (current.location.equals(target)) {
                return current.steps;
            }

            for (Coordinate next : current.location.orthogonal()) {
                if (isInBounds(next) && get(next).equals(Path.EMPTY) && !seen.contains(next)) {
                    seen.add(next);
                    queue.offer(new QueueState(next, current.steps + 1));
                }
            }
        }
        return null;
    }

    private record QueueState (Coordinate location, long steps){}
}
