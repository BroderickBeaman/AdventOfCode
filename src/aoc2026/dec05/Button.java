package aoc2026.dec05;

public interface Button {
    long press(long original);

    static Button fromString(String in) {
        if (in.startsWith("*")) {
            return new MultiplyButton(Long.parseLong(in.substring(1)));
        }
        if (in.startsWith("/")) {
            return new DivideButton(Long.parseLong(in.substring(1)));
        }
        if (in.contains("oct")) {
            return new OctalButton();
        }
        if (in.contains("bksp")) {
            return new BackspaceButton();
        }
        if (in.contains("->")) {
            String[] parts = in.split("->");
            return new ReplaceButton(parts[0], parts[1]);
        }
        return new AppendButton(Long.parseLong(in));
    }
}
