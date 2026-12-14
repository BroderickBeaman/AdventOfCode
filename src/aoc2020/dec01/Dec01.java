package aoc2020.dec01;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.List;

public class Dec01 extends AOCParent {

    private List<Long> input;

    @Override
    public void loadInput() {
        input = InputLoaderParent.loadLines().stream().map(Long::parseLong).toList();
    }

    @Override
    public void part1() {
        for (int i = 0; i < input.size() - 1; i++) {
            for (int j = i + 1; j < input.size(); j++) {
                if (input.get(i) + input.get(j) == 2020) {
                    printSolution(input.get(i) * input.get(j));
                    return;
                }
            }
        }
    }

    @Override
    public void part2() {
        for (int i = 0; i < input.size() - 2; i++) {
            long one = input.get(i);
            for (int j = i + 1; j < input.size() - 1; j++) {
                long two = input.get(j);
                if (one + two >= 2020) {
                    continue;
                }
                for (int k = j + 1; k < input.size(); k++) {
                    long three = input.get(k);
                    if (one + two + three == 2020) {
                        printSolution(one * two * three);
                        return;
                    }
                }
            }
        }
    }
}
