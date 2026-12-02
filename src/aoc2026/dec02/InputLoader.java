package aoc2026.dec02;

import framework.InputLoaderParent;

import java.util.ArrayList;
import java.util.List;

public class InputLoader extends InputLoaderParent {
    public static List<Colour> loadColours() {
        String line = loadLines().getFirst();
        List<Colour> colours = new ArrayList<>();
        for (char character : line.toCharArray()) {
            colours.add(Colour.fromChar(character));
        }
        return colours;
    }
}
