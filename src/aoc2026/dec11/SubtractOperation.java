package aoc2026.dec11;

import java.util.function.Predicate;

public class SubtractOperation extends Operation {
    public SubtractOperation(long operand, Predicate<Long> predicate, Long predicateOperand) {
        super(
                acc -> operand - acc,
                acc -> operand - acc,
                predicate,
                predicateOperand
        );
    }
}
