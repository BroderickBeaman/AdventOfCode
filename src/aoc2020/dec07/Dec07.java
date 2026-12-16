package aoc2020.dec07;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.HashMap;
import java.util.Map;

public class Dec07 extends AOCParent {

    private static final String TARGET = "shiny gold";
    private Map<String, Map<String, Long>> bagMap;

    @Override
    public void loadInput() {
        bagMap = new HashMap<>();
        for (String line : InputLoaderParent.loadLines()) {
            String[] words = line.split(" ");
            String currentBag = words[0] + " " + words[1];

            if (line.contains("no other bags")) {
                bagMap.put(currentBag, new HashMap<>());
                continue;
            }

            String contains = line.split(" contain ")[1];
            Map<String, Long> bagContents = new HashMap<>();
            for (String contents : contains.split(", ")) {
                String[] parts = contents.split(" ");
                long amount = Long.parseLong(parts[0]);
                String otherBagName = parts[1] + " " + parts[2];
                bagContents.put(otherBagName, amount);
            }
            bagMap.put(currentBag, bagContents);
        }
    }

    @Override
    public void part1() {
        Map<String, Boolean> containsGold = new HashMap<>();
        for (String bagKey : bagMap.keySet()) {
            traverseMapP1(bagKey, containsGold);
        }
        long solution = containsGold.values().stream().filter(Boolean::booleanValue).count();
        printSolution(solution);
    }

    @Override
    public void part2() {
        Map<String, Long> bagAmount = new HashMap<>();
        long solution = traverseMapP2(TARGET, bagAmount);
        printSolution(solution);
    }

    private boolean traverseMapP1(String bagKey, Map<String, Boolean> preCalculated) {
        if (preCalculated.containsKey(bagKey)) {
            return preCalculated.get(bagKey);
        }

        if (bagMap.get(bagKey).containsKey(TARGET)) {
            preCalculated.put(bagKey, true);
            return true;
        }

        boolean containsGold = false;
        for (String otherBag : bagMap.get(bagKey).keySet()) {
            containsGold = containsGold || traverseMapP1(otherBag, preCalculated);
        }
        preCalculated.put(bagKey, containsGold);
        return containsGold;
    }

    private long traverseMapP2(String bagKey, Map<String, Long> preCalculated) {
        if (preCalculated.containsKey(bagKey)) {
            return preCalculated.get(bagKey);
        }

        if (bagMap.get(bagKey).isEmpty()) {
            preCalculated.put(bagKey, 0L);
            return 0L;
        }

        long bagAmount = 0;
        for (Map.Entry<String, Long> otherBag : bagMap.get(bagKey).entrySet()) {
            bagAmount += otherBag.getValue() + otherBag.getValue() * traverseMapP2(otherBag.getKey(), preCalculated);
        }
        preCalculated.put(bagKey, bagAmount);
        return bagAmount;
    }
}
