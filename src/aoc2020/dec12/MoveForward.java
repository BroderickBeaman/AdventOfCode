package aoc2020.dec12;

import framework.utils.Coordinate;
import framework.utils.Direction;

public record MoveForward(long amount) implements Instruction {
    @Override
    public ShipState applyP1(ShipState current) {
        Direction direction = current.facing();
        Coordinate moveVector = new Coordinate((int) (direction.getRow() * amount), (int) (direction.getCol() * amount));
        return new ShipState(current.location().addCoordinate(moveVector), current.facing(), current.waypoint());
    }

    @Override
    public ShipState applyP2(ShipState current) {
        Coordinate waypoint = current.waypoint();
        Coordinate moveVector = new Coordinate((int) (waypoint.row() * amount), (int) (waypoint.col() * amount));
        return new ShipState(current.location().addCoordinate(moveVector), current.facing(), current.waypoint());
    }
}
