package aoc2026.dec05;

import framework.AOCParent;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Dec05 extends AOCParent {

    private List<Button> buttons;

    @Override
    public void loadInput() {
        buttons = InputLoader.loadButtons();
    }

    @Override
    public void part1() {
        Set<Long> uniqueValues = new HashSet<>();
        pressButtonsP1(0, 3, 0, uniqueValues);
        long solution = uniqueValues.stream().mapToLong(Long::longValue).sum();
        printSolution(solution);
    }

    @Override
    public void part2() {
        Set<Long> uniqueValues = new HashSet<>();
        pressButtonsP2(0, uniqueValues);
        long solution = uniqueValues.stream().mapToLong(Long::longValue).sum();
        printSolution(solution);
    }

    private void pressButtonsP1(int depth, int targetDepth, long currentValue, Set<Long> uniqueValues) {
        if (depth == targetDepth) {
            uniqueValues.add(currentValue);
            return;
        }

        for (Button button : buttons) {
            long nextValue = button.press(currentValue);
            pressButtonsP1(depth + 1, targetDepth, nextValue, uniqueValues);
        }
    }

    private void pressButtonsP2(long currentValue, Set<Long> uniqueValues) {
        if (uniqueValues.contains(currentValue)) {
            return;
        }
        uniqueValues.add(currentValue);
        for (Button button : buttons) {
            long nextValue = button.press(currentValue);
            if (nextValue > 9999) {
                continue;
            }
            pressButtonsP2(nextValue, uniqueValues);
        }
    }
}
