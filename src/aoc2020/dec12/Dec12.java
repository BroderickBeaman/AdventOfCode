package aoc2020.dec12;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Direction;

import java.util.List;

import static aoc2020.dec12.InputLoader.loadInstructions;

public class Dec12 extends AOCParent {

    private List<Instruction> input;

    @Override
    public void loadInput() {
        input = loadInstructions();
    }

    @Override
    public void part1() {
        ShipState state = new ShipState(new Coordinate(0, 0), Direction.E, new Coordinate(0, 0));
        for (Instruction instruction : input) {
            state = instruction.applyP1(state);
        }
        Coordinate finalPos = state.location();
        printSolution(Math.abs(finalPos.row()) + Math.abs(finalPos.col()));
    }

    @Override
    public void part2() {
        ShipState state = new ShipState(new Coordinate(0, 0), Direction.E, new Coordinate(-1, 10));
        for (Instruction instruction : input) {
            state = instruction.applyP2(state);
        }
        Coordinate finalPos = state.location();
        printSolution(Math.abs(finalPos.row()) + Math.abs(finalPos.col()));
    }
}
