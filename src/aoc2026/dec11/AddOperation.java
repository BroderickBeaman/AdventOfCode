package aoc2026.dec11;

import java.util.function.Predicate;

public class AddOperation extends Operation {
    public AddOperation(long operand, Predicate<Long> predicate, Long predicateOperand) {
        super(
                acc -> acc + operand,
                acc -> acc - operand,
                predicate,
                predicateOperand
        );
    }
}
