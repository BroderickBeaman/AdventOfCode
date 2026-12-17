package aoc2020.dec09;

import framework.AOCParent;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static framework.InputLoaderParent.loadLines;

public class Dec09 extends AOCParent {

    private static final int PREAMBLE_LENGTH = 25;

    private List<Long> input;

    @Override
    public void loadInput() {
        input = loadLines().stream().map(Long::parseLong).toList();
    }

    @Override
    public void part1() {
        printSolution(findBrokenLong());
    }

    @Override
    public void part2() {
        long target = findBrokenLong();
        for (int i = 0; i < input.size(); i++) {
            long total = 0;
            Set<Long> numsSoFar = new HashSet<>();
            for (int j = i; j < input.size(); j++) {
                long num = input.get(j);
                if (numsSoFar.contains(num)) {
                    break;
                }
                total += num;
                numsSoFar.add(num);
                if (total > target) {
                    break;
                }
                if (total == target) {
                    long min = numsSoFar.stream().mapToLong(Long::longValue).min().getAsLong();
                    long max = numsSoFar.stream().mapToLong(Long::longValue).max().getAsLong();
                    printSolution(min + max);
                    return;
                }
            }
        }
        throw new IllegalStateException("Could not find solution");
    }

    public long findBrokenLong() {
        for (int i = PREAMBLE_LENGTH; i < input.size(); i++) {
            long target = input.get(i);
            List<Long> subList = input.subList(i - PREAMBLE_LENGTH, i);
            boolean found = false;
            for (int left = 0; left < subList.size() - 1; left++) {
                for (int right = left + 1; right < subList.size(); right++) {
                    long leftLong = subList.get(left);
                    long rightLong = subList.get(right);
                    if (leftLong == rightLong) {
                        continue;
                    }
                    if (target == (leftLong + rightLong)) {
                        found = true;
                        break;
                    }
                }
                if (found) {
                    break;
                }
            }
            if (!found) {
                return target;
            }
        }
        throw new IllegalStateException("Could not find solution");
    }
}
