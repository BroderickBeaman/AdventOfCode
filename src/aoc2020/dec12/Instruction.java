package aoc2020.dec12;

public interface Instruction {
    ShipState applyP1(ShipState current);
    ShipState applyP2(ShipState current);
}
