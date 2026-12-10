package aoc2026.dec10;

import framework.InputLoaderParent;
import framework.utils.Grid;

import java.util.ArrayList;
import java.util.List;

public class InputLoader extends InputLoaderParent {

    public static List<Grid<Path>> loadPaths() {
        List<String> lines = loadLines();
        List<String> pathLines = new ArrayList<>();
        List<Grid<Path>> paths = new ArrayList<>();
        for (String line : lines) {
            if (line.isEmpty()) {
                paths.add(loadPath(pathLines));
                pathLines = new ArrayList<>();
            } else {
                pathLines.add(line);
            }
        }
        paths.add(loadPath(pathLines));
        return paths;
    }

    private static Grid<Path> loadPath(List<String> lines) {
        int rows = lines.size();
        int cols = lines.getFirst().length();
        Grid<Path> path = new Grid<>(Path.class, rows, cols);
        for (int row = 0; row < rows; row++) {
            String line = lines.get(row);
            for (int col = 0; col < cols; col++) {
                path.set(Path.fromChar(line.charAt(col)), row, col);
            }
        }
        return path;
    }


}
