package aoc2020.dec05;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.List;

public class Dec05 extends AOCParent {

    List<BoardingPass> boardingPasses;

    @Override
    public void loadInput() {
        boardingPasses = InputLoaderParent.loadLines().stream().map(BoardingPass::new).toList();
    }

    @Override
    public void part1() {
        long max = boardingPasses.stream().mapToLong(BoardingPass::seatId).max().getAsLong();
        printSolution(max);
    }

    @Override
    public void part2() {
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        long actualXor = 0;

        List<Long> seatIds = boardingPasses.stream().map(BoardingPass::seatId).toList();

        for (long num : seatIds) {
            if (num < min) min = num;
            if (num > max) max = num;
            actualXor ^= num;
        }

        long expectedXor = 0;
        for (long i = min; i <= max; i++) {
            expectedXor ^= i;
        }

        printSolution(expectedXor ^ actualXor);
    }
}
