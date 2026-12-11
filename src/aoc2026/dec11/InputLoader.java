package aoc2026.dec11;

import framework.InputLoaderParent;

import java.util.List;
import java.util.function.Predicate;

public class InputLoader extends InputLoaderParent {
    public static List<Operation> loadOperations() {
        return loadLines().stream().map(line -> {
            boolean containsPredicate = line.contains("if");
            String[] parts = line.split(" ");
            Predicate<Long> predicate = null;
            Long predicateOperand;
            if (containsPredicate) {
                boolean greaterThan = parts[7].equals(">");
                predicateOperand = Long.parseLong(parts[8]);
                predicate = greaterThan ? acc -> acc > predicateOperand : acc -> acc < predicateOperand;
            } else {
                predicateOperand = null;
            }

            if (parts[3].equals("+")) {
                return new AddOperation(Long.parseLong(parts[4]), predicate, predicateOperand);
            }
            return new SubtractOperation(Long.parseLong(parts[2]), predicate, predicateOperand);
        }).toList();
    }
}
