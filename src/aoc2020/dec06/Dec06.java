package aoc2020.dec06;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.*;

public class Dec06 extends AOCParent {

    private List<String> input;

    @Override
    public void loadInput() {
        input = InputLoaderParent.loadLines();
    }

    @Override
    public void part1() {
        List<Set<Character>> groups = new ArrayList<>();
        Set<Character> group = new HashSet<>();
        for (String line : input) {
            if (line.isEmpty()) {
                groups.add(group);
                group = new HashSet<>();
                continue;
            }
            for (char c : line.toCharArray()) {
                group.add(c);
            }
        }
        groups.add(group);
        long solution = groups.stream().mapToLong(Set::size).sum();
        printSolution(solution);
    }

    @Override
    public void part2() {
        long solution = 0;
        List<Set<Character>> groups = new ArrayList<>();
        for (String line : input) {
            if (line.isEmpty()) {
                for (int i = 1; i < groups.size(); i++) {
                    groups.getFirst().retainAll(groups.get(i));
                }
                solution += groups.getFirst().size();
                groups = new ArrayList<>();
                continue;
            }
            Set<Character> group = new HashSet<>();
            for (char c : line.toCharArray()) {
                group.add(c);
            }
            groups.add(group);
        }
        for (int i = 1; i < groups.size(); i++) {
            groups.getFirst().retainAll(groups.get(i));
        }
        solution += groups.getFirst().size();
        printSolution(solution);
    }
}
