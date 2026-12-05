package aoc2026.dec05;

public class AppendButton implements Button {

    private final long value;

    public AppendButton(long value) {
        this.value = value;
    }

    @Override
    public long press(long original) {
        if (original == 0L) {
            return value;
        }
        return Long.parseLong(original + String.valueOf(value));
    }
}
