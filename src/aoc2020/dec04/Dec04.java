package aoc2020.dec04;

import framework.AOCParent;

import java.util.List;

public class Dec04 extends AOCParent {

    private List<Passport> passports;

    @Override
    public void loadInput() {
        passports = InputLoader.loadPassports();
    }

    @Override
    public void part1() {
        long solution = passports.stream().filter(Passport::isValidP1).count();
        printSolution(solution);
    }

    @Override
    public void part2() {
        long solution = passports.stream().filter(Passport::isValidP2).count();
        printSolution(solution);
    }
}
