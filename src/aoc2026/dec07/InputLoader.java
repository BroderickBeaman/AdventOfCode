package aoc2026.dec07;

import framework.InputLoaderParent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InputLoader extends InputLoaderParent {

    public static Map<String, Hint> loadHintMap() {
        Map<String, Hint> hintMap = new HashMap<>();
        for (String line : loadLines()) {
            Hint hint = Hint.fromString(line);
            hintMap.put(hint.getKey(), hint);
        }
        return hintMap;
    }

    public static List<Hint> loadHintList() {
        return loadLines().stream().map(Hint::fromString).toList();
    }
}
