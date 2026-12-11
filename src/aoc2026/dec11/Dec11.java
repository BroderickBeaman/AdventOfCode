package aoc2026.dec11;

import framework.AOCParent;

import java.util.ArrayList;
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
        long id = 2026L;
        List<Range> ranges = new ArrayList<>();
        ranges.add(new Range(id, id));
        for (int i = operations.size() - 1; i >= 0; i--) {
            Operation operation = operations.get(i);
            List<Range> tempRanges = new ArrayList<>(ranges);
            for (Range range : tempRanges) {
                List<Range> resultingRanges = operation.undo(range);
                ranges.addAll(resultingRanges);
            }
            ranges = Range.merge(ranges);
        }
        long solution = ranges.stream().mapToLong(Range::size).sum();
        printSolution(solution);
    }
}
