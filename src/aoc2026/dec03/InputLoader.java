package aoc2026.dec03;

import framework.InputLoaderParent;
import framework.utils.Grid;

import java.util.List;

public class InputLoader extends InputLoaderParent {
    public static Grid<Boolean> loadGrid() {
        List<String> lines = loadLines();
        int rows = lines.size();
        int cols = lines.getFirst().length();
        Grid<Boolean> grid = new Grid<>(Boolean.class, rows, cols);
        for (int col = 0; col < cols; col++) {
            for (int row = 0; row < rows; row++) {
                boolean tree = lines.get(row).charAt(col) == '#';
                grid.set(tree, row, col);
            }
        }
        return grid;
    }
}
