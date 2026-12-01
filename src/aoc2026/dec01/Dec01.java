package aoc2026.dec01;

import framework.AOCParent;

import java.util.*;

public class Dec01 extends AOCParent {

    private List<Long> crateIds;

    @Override
    public void loadInput() {
        crateIds = InputLoader.loadCrateIds();
    }

    @Override
    public void part1() {
        printSolution(solution((a,b) -> b.getValue().compareTo(a.getValue())));
    }

    @Override
    public void part2() {
        printSolution(solution(Map.Entry.comparingByValue()));
    }

    /**
     * Same algorithm for both parts, all that differs is the sort order
     * @param entryComparator how to compare entries
     * @return the top or bottom 3 keys multiplied together
     */
    private long solution(Comparator<Map.Entry<Long, Long>> entryComparator) {
        Map<Long, Long> crateIdCount = new HashMap<>();
        for (Long crateId : crateIds) {
            crateIdCount.merge(crateId, 1L, Long::sum);
        }
        List<Map.Entry<Long, Long>> countList = new ArrayList<>(crateIdCount.entrySet());
        countList.sort(entryComparator);
        long solution = countList.getFirst().getKey();
        for (int i = 1; i < 3; i++) {
            solution *= countList.get(i).getKey();
        }
        return solution;
    }
}
