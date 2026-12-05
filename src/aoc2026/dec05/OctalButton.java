package aoc2026.dec05;

public class OctalButton implements Button {
    @Override
    public long press(long original) {
        String octalString = Long.toOctalString(original);
        return Long.parseLong(octalString);
    }
}
