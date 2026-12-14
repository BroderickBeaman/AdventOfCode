package aoc2020.dec03;

import framework.AOCParent;
import framework.InputLoaderParent;
import framework.utils.Coordinate;
import framework.utils.Grid;

import java.util.List;

public class Dec03 extends AOCParent {

    private Grid<Hill> hill;

    @Override
    public void loadInput() {
        List<String> lines = InputLoaderParent.loadLines();
        final int rows = lines.size();
        final int cols = lines.getFirst().length();
        hill = new Grid<>(Hill.class, rows, cols);
        for (int row = 0; row < rows; row++) {
            String line = lines.get(row);
            for (int col = 0; col < cols; col++) {
                hill.set(Hill.fromChar(line.charAt(col)), row, col);
            }
        }
    }

    @Override
    public void part1() {
        Coordinate slope = new Coordinate(1, 3);
        long treeCount = solveForSlope(slope);
        printSolution(treeCount);
    }


    @Override
    public void part2() {
        List<Coordinate> slopes = List.of(
                new Coordinate(1, 1),
                new Coordinate(1, 3),
                new Coordinate(1, 5),
                new Coordinate(1, 7),
                new Coordinate(2, 1)
        );
        long solution = slopes.stream().mapToLong(this::solveForSlope).reduce(1, (a,b) -> a * b);
        printSolution(solution);
    }

    private long solveForSlope(Coordinate slope) {
        Coordinate current = new Coordinate(0, 0);
        long treeCount = 0;
        while (current.row() < hill.rows()) {
            if (hill.get(current).equals(Hill.TREE)) {
                treeCount++;
            }
            current = new Coordinate(current.row() + slope.row(), (current.col() + slope.col()) % hill.cols());
        }
        return treeCount;
    }
}
