package aoc2026.dec03;

import framework.AOCParent;
import framework.utils.Coordinate;
import framework.utils.Grid;

import java.util.List;

public class Dec03 extends AOCParent {

    private Grid<Boolean> grid;

    @Override
    public void loadInput() {
        grid = InputLoader.loadGrid();
    }

    @Override
    public void part1() {
        final int rows = grid.rows(); final int cols = grid.cols();
        final List<Coordinate> treeLocations = grid.findValues(true);

        long squareCount = 0;

        for (Coordinate treeLocation : treeLocations) {
            int currentRow = treeLocation.row();
            int currentCol = treeLocation.col();
            for (int i = 1; currentRow + i < rows && currentCol + i < cols; i++) {
                int newRow = treeLocation.row() + i;
                int newCol = treeLocation.col() + i;

                if (grid.get(currentRow, newCol)
                    && grid.get(newRow, currentCol)
                    && grid.get(newRow, newCol)
                ) {
                    squareCount++;
                }
            }
        }

        printSolution(squareCount);
    }

    @Override
    public void part2() {

    }
}
