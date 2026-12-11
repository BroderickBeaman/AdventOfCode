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

    public List<Range> undo(Range original) {
        List<Range> newRanges = new ArrayList<>();
        Range initialUndone = Range.fromEnds(undoOperation.apply(original.start()), undoOperation.apply(original.end()));

        // reverse operation always happens if there's no predicate
        if (predicate == null) {
            newRanges.add(initialUndone);
            return newRanges;
        }

        Range nothingHappened = subrangeNotMeetingPredicate(original);
        if (nothingHappened != null) {
            newRanges.add(nothingHappened);
        }

        Range somethingHappened = subrangeMeetingPredicate(initialUndone);
        if (somethingHappened != null) {
            newRanges.add(somethingHappened);
        }

        return newRanges;
    }

    private Range subrangeMeetingPredicate(Range range) {
        // If both ends satisfy predicate, return the whole thing
        if (predicate.test(range.start()) && predicate.test(range.end())) {
            return range;
        }

        // If neither end satisfies predicate, return null
        if (!predicate.test(range.start()) && !predicate.test(range.end())) {
            return null;
        }

        if (predicate.test(range.start())) {
            return new Range(range.start(), predicateOperand - 1);
        } else {
            return new Range(predicateOperand + 1, range.end());
        }
    }

    private Range subrangeNotMeetingPredicate(Range range) {
        // If neither end satisfies predicate, return whole range
        if (!predicate.test(range.start()) && !predicate.test(range.end())) {
            return range;
        }

        // If both ends satisfy predicate, return null
        if (predicate.test(range.start()) && predicate.test(range.end())) {
            return null;
        }

        if (predicate.test(range.start())) {
            return new Range(predicateOperand, range.end());
        } else {
            return new Range(range.start(), predicateOperand);
        }
    }

}
