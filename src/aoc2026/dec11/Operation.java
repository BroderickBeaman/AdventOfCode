package aoc2026.dec11;

import java.util.function.Function;
import java.util.function.Predicate;

public abstract class Operation {
    protected Function<Long, Long> operation;
    protected Predicate<Long> predicate;

    public Operation(Function<Long, Long> operation, Predicate<Long> predicate) {
        this.operation = operation;
        this.predicate = predicate;
    }

    public long apply(long acc) {
        if (predicate == null || predicate.test(acc)) {
            return operation.apply(acc);
        }
        return acc;
    }
}
