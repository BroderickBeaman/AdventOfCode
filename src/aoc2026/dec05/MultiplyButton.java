package aoc2026.dec05;

public class MultiplyButton implements Button {

    private final long value;

    public MultiplyButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long original) {
        return original * value;
    }
}
