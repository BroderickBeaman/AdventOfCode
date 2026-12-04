package aoc2026.dec04;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.List;

public class Dec04 extends AOCParent {

    List<String> barcodes;

    @Override
    public void loadInput() {
        barcodes = InputLoaderParent.loadLines();
    }

    @Override
    public void part1() {
        long solution = barcodes.stream().mapToLong(this::calculateShortest).sum();
        printSolution(solution);
    }

    @Override
    public void part2() {
        String combined = String.join("", barcodes);
        long solution = calculateShortest(combined);
        printSolution(solution);
    }

    private long calculateShortest(String barcode) {
        long solution = 0;
        for (int chunkSize = 1; chunkSize <= barcode.length(); chunkSize++) {
            StringBuilder chunk = new StringBuilder(barcode.substring(0, chunkSize));
            if (compareChunk(barcode, chunk)) {
                solution = chunkSize;
                break;
            }
        }
        return solution;
    }

    private boolean compareChunk(String target, StringBuilder test) {
        final int chunkSize = test.length();
        for (int start = 0; start < target.length(); start += chunkSize) {
            int end = Math.min(start + chunkSize, target.length());
            for (int i = 0; i < end - start; i++) {
                char targetChar = target.charAt(start + i);
                char testChar = test.charAt(i);
                if (testChar == '?') {
                    test.setCharAt(i, targetChar);
                } else if (targetChar != '?' && targetChar != testChar) {
                    return false;
                }
            }
        }
        return true;
    }
}
