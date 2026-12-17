package aoc2020.dec12;

import framework.utils.Coordinate;
import framework.utils.Direction;

public record MoveAbsolute(Direction direction, long amount) implements Instruction {
    @Override
    public ShipState applyP1(ShipState current) {
        Coordinate moveVector = new Coordinate((int) (direction.getRow() * amount), (int) (direction.getCol() * amount));
        return new ShipState(current.location().addCoordinate(moveVector), current.facing(), current.waypoint());
    }

    @Override
    public ShipState applyP2(ShipState current) {
        Coordinate moveVector = new Coordinate((int) (direction.getRow() * amount), (int) (direction.getCol() * amount));
        return new ShipState(current.location(), current.facing(), current.waypoint().addCoordinate(moveVector));
    }
}
