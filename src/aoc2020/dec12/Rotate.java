package aoc2020.dec12;

import framework.utils.Coordinate;
import framework.utils.Direction;

import java.util.List;

public record Rotate(boolean clockwise, int degrees) implements Instruction {

    private static final List<Direction> CLOCKWISE = List.of(Direction.N, Direction.E, Direction.S, Direction.W);
    private static final List<Direction> COUNTER_CLOCKWISE = List.of(Direction.N, Direction.W, Direction.S, Direction.E);

    @Override
    public ShipState applyP1(ShipState current) {
        int rotationAmount = degrees / 90;
        Direction facing = current.facing();
        if (clockwise) {
            int index = (CLOCKWISE.indexOf(facing) + rotationAmount) % 4;
            facing = CLOCKWISE.get(index);
        } else {
            int index = (COUNTER_CLOCKWISE.indexOf(facing) + rotationAmount) % 4;
            facing = COUNTER_CLOCKWISE.get(index);
        }
        return new ShipState(current.location(), facing, current.waypoint());
    }

    @Override
    public ShipState applyP2(ShipState current) {
        int rotationAmount = (degrees / 90) % 4;
        Coordinate waypoint = current.waypoint();
        for (int i = 0; i < rotationAmount; i++) {
            waypoint = clockwise ? rotateWaypointClockwise(waypoint) : rotateWaypointCounterClockwise(waypoint);
        }
        return new ShipState(current.location(), current.facing(), waypoint);
    }

    private Coordinate rotateWaypointClockwise(Coordinate waypoint) {
        int newRow = waypoint.col();
        int newCol = -waypoint.row();
        return new Coordinate(newRow, newCol);
    }

    private Coordinate rotateWaypointCounterClockwise(Coordinate waypoint) {
        int newRow = -waypoint.col();
        int newCol = waypoint.row();
        return new Coordinate(newRow, newCol);
    }
}
