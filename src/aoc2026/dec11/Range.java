package aoc2026.dec11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public record Range(long start, long end) implements Comparable<Range> {

    private static final Comparator<Range> COMPARATOR = Comparator.comparingLong(Range::start)
                    .thenComparingLong(Range::end);

    public long size() {
        return end - start + 1;
    }

    public static List<Range> merge(List<Range> ranges) {
        if (ranges == null || ranges.isEmpty()) {
            return List.of();
        }

        List<Range> sorted = new ArrayList<>(ranges);
        Collections.sort(sorted);

        List<Range> merged = new ArrayList<>();
        Range current = sorted.get(0);
        for (int i = 1; i < sorted.size(); i++) {
            Range next = sorted.get(i);
            if (overlapsOrTouches(current, next)) {
                current = new Range(current.start(), Math.max(current.end(), next.end()));
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        return merged;
    }

    private static boolean overlapsOrTouches(Range current, Range next) {
        return next.start() <= current.end() || next.start() == current.end() + 1;
    }

    public static Range fromEnds(long first, long second) {
        return new Range(Math.min(first, second), Math.max(first, second));
    }

    @Override
    public int compareTo(Range o) {
        return COMPARATOR.compare(this, o);
    }
}
