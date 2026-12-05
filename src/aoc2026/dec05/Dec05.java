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
        pressButtons(0, 3, 0, uniqueValues);
        long solution = uniqueValues.stream().mapToLong(Long::longValue).sum();
        printSolution(solution);
    }

    @Override
    public void part2() {

    }

    private void pressButtons(int depth, int targetDepth, long currentValue, Set<Long> uniqueValues) {
        if (depth == targetDepth) {
            uniqueValues.add(currentValue);
            return;
        }

        for (Button button : buttons) {
            long nextValue = button.press(currentValue);
            pressButtons(depth + 1, targetDepth, nextValue, uniqueValues);
        }
    }
}
