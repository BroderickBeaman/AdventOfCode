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

                if (isSquarePt1(currentRow, currentCol, newRow, newCol)) {
                    squareCount++;
                }
            }
        }

        printSolution(squareCount);
    }

    @Override
    public void part2() {
        final int rows = grid.rows(); final int cols = grid.cols();
        final List<Coordinate> treeLocations = grid.findValues(true);

        long squareCount = 0;

        for (Coordinate topLeft : treeLocations) {
            for (int size = 1; size < rows; size++) {
                for (int rotation = 0; rotation < size; rotation++) {
                    Coordinate topRight = topLeft.addCol(size - rotation).addRow(rotation);
                    Coordinate bottomRight = topRight.addRow(size - rotation).addCol(-rotation);
                    Coordinate bottomLeft = topLeft.addRow(size - rotation).addCol(-rotation);
                    if (isSquarePt2(topRight, bottomRight, bottomLeft)) {
                        squareCount++;
                    }
                }
            }
        }

        printSolution(squareCount);
    }

    private boolean isSquarePt1(
            int currentRow,
            int currentCol,
            int newRow,
            int newCol
    ) {
        return grid.isInBounds(currentRow, newCol) &&
                grid.get(currentRow, newCol) &&
                grid.isInBounds(newRow, currentCol) &&
                grid.get(newRow, currentCol) &&
                grid.isInBounds(newRow, newCol) &&
                grid.get(newRow, newCol);
    }

    private boolean isSquarePt2(
            Coordinate topRight,
            Coordinate bottomRight,
            Coordinate bottomLeft) {
        return grid.isInBounds(topRight) &&
                grid.get(topRight) &&
                grid.isInBounds(bottomRight) &&
                grid.get(bottomRight) &&
                grid.isInBounds(bottomLeft) &&
                grid.get(bottomLeft);
    }
}
