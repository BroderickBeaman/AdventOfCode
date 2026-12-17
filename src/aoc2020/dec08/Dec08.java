package aoc2020.dec08;

import framework.AOCParent;
import framework.InputLoaderParent;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Dec08 extends AOCParent {

    private List<String> lines;

    @Override
    public void loadInput() {
        lines = InputLoaderParent.loadLines();
    }

    @Override
    public void part1() {
        long acc = 0;
        int pointer = 0;
        Set<Integer> seen = new HashSet<>();
        while (!seen.contains(pointer)) {
            seen.add(pointer);
            String[] parts = lines.get(pointer).split(" ");
            long operand = Long.parseLong(parts[1]);
            switch (parts[0]) {
                case "nop" -> pointer++;
                case "acc" -> {
                    acc += operand;
                    pointer++;
                }
                case "jmp" -> {
                    pointer += operand;
                }
                case null, default -> throw new IllegalStateException("Unsupported Operation");
            }
        }
        printSolution(acc);
    }

    @Override
    public void part2() {
        for (int i = 0; i < lines.size(); i++) {
            String[] tempParts = lines.get(i).split(" ");
            if (tempParts[0].equals("acc")) {
                continue;
            }

            String newInstruction = tempParts[0].equals("nop") ? "jmp " + tempParts[1] : "nop " + tempParts[1];
            List<String> newProgram = new ArrayList<>(lines);
            newProgram.set(i, newInstruction);

            long acc = 0;
            int pointer = 0;
            Set<Integer> seen = new HashSet<>();
            while (!seen.contains(pointer) && !(pointer >= newProgram.size()) && !(pointer < 0)) {
                seen.add(pointer);
                String[] parts = newProgram.get(pointer).split(" ");
                long operand = Long.parseLong(parts[1]);
                switch (parts[0]) {
                    case "nop" -> pointer++;
                    case "acc" -> {
                        acc += operand;
                        pointer++;
                    }
                    case "jmp" -> {
                        pointer += operand;
                    }
                    case null, default -> throw new IllegalStateException("Unsupported Operation");
                }
            }
            if (pointer == newProgram.size()) {
                printSolution(acc);
                return;
            }
        }
    }
}
