package aoc2026.dec09;

import framework.InputLoaderParent;
import framework.utils.Grid;

import java.util.List;

public class InputLoader extends InputLoaderParent {
    public static Grid<Trace> loadGrid() {
        List<String> lines = loadLines();
        final int rows = lines.size();
        final int cols = lines.getFirst().length();
        Grid<Trace> grid = new Grid<>(Trace.class, rows, cols);
        for (int row = 0; row < rows; row++) {
            String line = lines.get(row);
            for (int col = 0; col < cols; col++) {
                grid.set(Trace.fromChar(line.charAt(col)), row, col);
            }
        }
        return grid;
    }
}
