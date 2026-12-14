package aoc2020.dec02;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.List;

public class Dec02 extends AOCParent {

    private List<Password> passwords;

    @Override
    public void loadInput() {
        passwords = InputLoaderParent.loadLines().stream().map(Password::fromString).toList();
    }

    @Override
    public void part1() {
        printSolution(passwords.stream().filter(Password::isValidP1).count());
    }

    @Override
    public void part2() {
        printSolution(passwords.stream().filter(Password::isValidP2).count());
    }
}
