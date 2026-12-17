package aoc2020.dec11;

import framework.InputLoaderParent;
import framework.utils.Grid;

import java.util.List;

public class InputLoader extends InputLoaderParent {
    public static Grid<Seat> loadSeatMap() {
        List<String> lines = loadLines();
        int rows = lines.size();
        int cols = lines.getFirst().length();
        Grid<Seat> seatMap = new Grid<>(Seat.class, rows, cols);
        for (int row = 0; row < rows; row++) {
            String line = lines.get(row);
            for (int col = 0; col < cols; col++) {
                seatMap.set(Seat.fromChar(line.charAt(col)), row, col);
            }
        }
        return seatMap;
    }
}
