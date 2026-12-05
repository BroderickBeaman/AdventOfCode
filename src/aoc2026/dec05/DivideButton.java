package aoc2026.dec05;

public class DivideButton implements Button {

    private final long value;

    public DivideButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long original) {
        return original / value;
    }
}
