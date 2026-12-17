package aoc2020.dec12;

import framework.utils.Coordinate;
import framework.utils.Direction;

public record ShipState(Coordinate location, Direction facing, Coordinate waypoint) {
}
