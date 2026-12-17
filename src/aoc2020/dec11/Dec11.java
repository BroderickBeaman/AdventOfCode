package aoc2020.dec11;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Grid;

import java.util.Optional;
import java.util.Set;

import static aoc2020.dec11.InputLoader.loadSeatMap;

public class Dec11 extends AOCParent {

    private static final Set<Coordinate> DIRECTIONS = Set.of(
            new Coordinate(-1, 0), // North
            new Coordinate(1, 0), // South
            new Coordinate(0, 1), // East
            new Coordinate(0, -1), //West
            new Coordinate(-1, 1), // Northeast
            new Coordinate(-1, -1), // Northwest
            new Coordinate(1, 1), // Southeast
            new Coordinate(1, -1) // Southwest
    );

    private Grid<Seat> input;

    @Override
    public void loadInput() {
        input = loadSeatMap();
    }

    @Override
    public void part1() {
        Grid<Seat> seatMap;
        Grid<Seat> newMap = new Grid<>(Seat.class, input);
        do {
            seatMap = new Grid<>(Seat.class, newMap);
            for (int row = 0; row < seatMap.rows(); row++) {
                for (int col = 0; col < seatMap.cols(); col++) {
                    Coordinate location = new Coordinate(row, col);
                    Seat seat = seatMap.get(row, col);
                    switch (seat) {
                        case EMPTY -> {
                            Set<Coordinate> adjacent = location.adjacent();
                            boolean keep = adjacent.stream()
                                    .filter(seatMap::isInBounds)
                                    .map(seatMap::get)
                                    .anyMatch(s -> s == Seat.OCCUPIED);
                            if (!keep) {
                                newMap.set(Seat.OCCUPIED, location);
                            }
                        }
                        case OCCUPIED -> {
                            Set<Coordinate> adjacent = location.adjacent();
                            boolean replace = adjacent.stream()
                                    .filter(seatMap::isInBounds)
                                    .map(seatMap::get)
                                    .filter(s -> s == Seat.OCCUPIED)
                                    .count() >= 4;
                            if (replace) {
                                newMap.set(Seat.EMPTY, location);
                            }
                        }
                        case FLOOR -> {
                            //no-op
                        }
                    }
                }
            }
        } while (!seatMap.equals(newMap));
        long solution = seatMap.findValues(Seat.OCCUPIED).size();
        printSolution(solution);
    }

    @Override
    public void part2() {
        Grid<Seat> seatMap;
        Grid<Seat> newMap = new Grid<>(Seat.class, input);
        do {
            seatMap = new Grid<>(Seat.class, newMap);
            for (int row = 0; row < seatMap.rows(); row++) {
                for (int col = 0; col < seatMap.cols(); col++) {
                    Coordinate location = new Coordinate(row, col);
                    Seat seat = seatMap.get(row, col);
                    Grid<Seat> finalSeatMap = seatMap;
                    switch (seat) {
                        case EMPTY -> {
                            boolean keep = DIRECTIONS.stream()
                                    .map(d -> firstSeatInDirection(finalSeatMap, location, d))
                                    .filter(Optional::isPresent)
                                    .anyMatch(s -> s.get().equals(Seat.OCCUPIED));
                            if (!keep) {
                                newMap.set(Seat.OCCUPIED, location);
                            }
                        }
                        case OCCUPIED -> {
                            boolean replace = DIRECTIONS.stream()
                                    .map(d -> firstSeatInDirection(finalSeatMap, location, d))
                                    .filter(Optional::isPresent)
                                    .map(Optional::get)
                                    .filter(s -> s == Seat.OCCUPIED)
                                    .count() >= 5;
                            if (replace) {
                                newMap.set(Seat.EMPTY, location);
                            }
                        }
                        case FLOOR -> {
                            //no-op
                        }
                    }
                }
            }
        } while (!seatMap.equals(newMap));
        long solution = seatMap.findValues(Seat.OCCUPIED).size();
        printSolution(solution);
    }

    private Optional<Seat> firstSeatInDirection(Grid<Seat> seatMap, Coordinate location, Coordinate direction) {
        Coordinate newLocation = location.addCoordinate(direction);
        while (seatMap.isInBounds(newLocation)) {
            Seat seat = seatMap.get(newLocation);
            if (seat == Seat.OCCUPIED || seat == Seat.EMPTY) {
                return Optional.of(seat);
            }
            newLocation = newLocation.addCoordinate(direction);
        }
        return Optional.empty();
    }
}
