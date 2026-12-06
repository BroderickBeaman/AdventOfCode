package aoc2026.dec06;

import framework.InputLoaderParent;

import java.util.*;

public class InputLoader extends InputLoaderParent {

//    public static Set<Integer> loadUniqueNumbers() {
//        List<String> lines = loadLines();
//        Set<Integer> numbers = new HashSet<>();
//        for (String line : lines) {
//            String[] parts = line.split("-");
//            numbers.add(Integer.parseInt(parts[0]));
//            parts = parts[1].split(",");
//            for (String part : parts) {
//                numbers.add(Integer.parseInt(part));
//            }
//        }
//
//        return numbers;
//    }

    public static Map<Integer, Set<Integer>> loadWireMap() {
        List<String> lines = loadLines();
        Map<Integer, Set<Integer>> wireMap = new HashMap<>();
        for (String line : lines) {
            String[] parts = line.split("-");
            Integer leftInt = Integer.parseInt(parts[0]);
            parts = parts[1].split(",");
            for (String rightPart : parts) {
                Integer rightInt = Integer.parseInt(rightPart);
                wireMap.computeIfAbsent(leftInt, k -> new HashSet<>()).add(rightInt);
                wireMap.computeIfAbsent(rightInt, k -> new HashSet<>()).add(leftInt);
            }
        }

        return wireMap;
    }
}
