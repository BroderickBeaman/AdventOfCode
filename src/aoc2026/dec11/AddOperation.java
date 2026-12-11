package aoc2026.dec11;

import java.util.function.Predicate;

public class AddOperation extends Operation {
    public AddOperation(long operand, Predicate<Long> predicate) {
        super(acc -> acc + operand, predicate);
    }
}
