package aoc2026.dec11;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class Operation {
    protected Function<Long, Long> operation;
    protected Function<Long, Long> undoOperation;
    protected Predicate<Long> predicate;
    protected Long predicateOperand;

    public Operation(Function<Long, Long> operation, Function<Long, Long> undoOperation, Predicate<Long> predicate, Long predicateOperand) {
        this.operation = operation;
        this.undoOperation = undoOperation;
        this.predicate = predicate;
        this.predicateOperand = predicateOperand;
    }

    public long apply(long acc) {
        if (predicate == null || predicate.test(acc)) {
            return operation.apply(acc);
        }
        return acc;
    }

    public List<Range> undo(Range range) {
        Range newRange = Range.fromEnds(undoOperation.apply(range.start()), undoOperation.apply(range.end()));
        List<Range> newRanges = new ArrayList<>();

        // reverse operation always happens if there's no predicate
        if (predicate == null) {
            newRanges.add(newRange);
            return newRanges;
        }

        // If there's a predicate, there's always a chance that it didn't happen
        newRanges.add(range);

        // New range entirely passes the predicate
        if (predicate.test(newRange.start()) && predicate.test(newRange.end())) {
            newRanges.add(newRange);
            return newRanges;
        }

        // New range falls entirely outside the predicate gate
        if (!predicate.test(newRange.start()) && !predicate.test(newRange.end())) {
            return newRanges;
        }

        if (predicate.test(newRange.start())) {
            newRanges.add(new Range(newRange.start(), predicateOperand - 1));
        } else {
            newRanges.add(new Range(predicateOperand + 1, newRange.end()));
        }

        return newRanges;
    }

}
