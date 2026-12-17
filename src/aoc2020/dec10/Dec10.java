package aoc2020.dec10;

import framework.AOCParent;

import java.util.*;

import static framework.InputLoaderParent.loadLines;

public class Dec10 extends AOCParent {

    private List<Long> input;

    @Override
    public void loadInput() {
        input = loadLines().stream().map(Long::parseLong).toList();
    }

    @Override
    public void part1() {
        List<Long> adapters = new ArrayList<>(input);
        Collections.sort(adapters);
        long current = 0;
        long onesCount = 0;
        long threesCount = 1; // There is always a diff to the end of 3
        for (Long adapter : adapters) {
            long diff = adapter - current;
            if (diff == 1) {
                onesCount++;
            }
            if (diff == 3) {
                threesCount++;
            }
            current = adapter;
        }
        printSolution(onesCount * threesCount);
    }

    @Override
    public void part2() {
        Set<Long> adapters = new HashSet<>(input);
        long max = adapters.stream().mapToLong(Long::longValue).max().getAsLong();
        long solution = numPossibilities(adapters, 0L, new HashMap<>(), max);
        printSolution(solution);
    }

    private long numPossibilities(Set<Long> adapters, long adapter, Map<Long, Long> runningTotals, long max) {
        if (runningTotals.containsKey(adapter)) {
            return runningTotals.get(adapter);
        }
        if (adapter == max) {
            return 1;
        }
        if (!adapters.contains(adapter) && adapter != 0) {
            runningTotals.put(adapter, 0L);
            return 0L;
        }
        long plusOne = numPossibilities(adapters, adapter + 1, runningTotals, max);
        long plusTwo = numPossibilities(adapters, adapter + 2, runningTotals, max);
        long plusThree = numPossibilities(adapters, adapter + 3, runningTotals, max);
        long total = plusOne + plusTwo + plusThree;
        runningTotals.put(adapter, total);
        return total;
    }
}
