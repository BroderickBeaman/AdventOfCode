package aoc2020.dec12;

import framework.InputLoaderParent;
import framework.utils.Direction;

import java.util.List;

public class InputLoader extends InputLoaderParent {
    public static List<Instruction> loadInstructions() {
        return loadLines().stream().map(InputLoader::fromString).toList();
    }

    private static Instruction fromString(String in) {
        char id = in.charAt(0);
        int amount = Integer.parseInt(in.substring(1));
        return switch (id) {
            case 'N' -> new MoveAbsolute(Direction.N, amount);
            case 'S' -> new MoveAbsolute(Direction.S, amount);
            case 'E' -> new MoveAbsolute(Direction.E, amount);
            case 'W' -> new MoveAbsolute(Direction.W, amount);
            case 'L' -> new Rotate(false, amount);
            case 'R' -> new Rotate(true, amount);
            case 'F' -> new MoveForward(amount);
            default -> throw new IllegalArgumentException("Unsupported Instruction: " + id);
        };
    }
}
