package aoc2026.dec05;

public class BackspaceButton implements Button {
    @Override
    public long press(long original) {
        String originalString = String.valueOf(original);
        if (originalString.length() == 1) {
            return 0L;
        }
        return Long.parseLong(originalString.substring(0, originalString.length() - 1));
    }
}
