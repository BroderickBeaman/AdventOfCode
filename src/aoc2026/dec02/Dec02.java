package aoc2026.dec02;

import framework.AOCParent;

import java.util.Collections;
import java.util.List;

public class Dec02 extends AOCParent {

    private List<Colour> colours;

    @Override
    public void loadInput() {
        colours = InputLoader.loadColours();
    }

    @Override
    public void part1() {
        printSolution(totalDistance());
    }

    @Override
    public void part2() {
        Collections.sort(colours);
        printSolution(totalDistance());
    }

    private long totalDistance() {
        Colour position = Colour.RED;
        long distance = 0;
        for (Colour colour : colours) {
            distance += position.distanceTo(colour);
            position = colour;
        }
        return distance;
    }
}
