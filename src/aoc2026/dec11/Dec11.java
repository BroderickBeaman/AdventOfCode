package aoc2026.dec11;

import framework.AOCParent;

import java.util.List;

public class Dec11 extends AOCParent {

    List<Operation> operations;

    @Override
    public void loadInput() {
        operations = InputLoader.loadOperations();
    }

    @Override
    public void part1() {
        long acc = 2026;
        for (Operation operation : operations) {
            acc = operation.apply(acc);
        }
        printSolution(acc);
    }

    @Override
    public void part2() {

    }
}
