package aoc2026.dec01;

import framework.InputLoaderParent;

import java.util.List;

public class InputLoader extends InputLoaderParent {

    public static List<Long> loadCrateIds() {
        return loadLines().stream().map(Long::parseLong).toList();
    }
}
