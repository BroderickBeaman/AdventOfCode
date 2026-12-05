package aoc2026.dec05;

public class ReplaceButton implements Button {

    private final String toReplace;
    private final String replaceWith;

    public ReplaceButton(String toReplace, String replaceWith) {
        this.toReplace = toReplace;
        this.replaceWith = replaceWith;
    }

    @Override
    public long press(long original) {
        String originalString = String.valueOf(original);
        return Long.parseLong(originalString.replace(toReplace, replaceWith));
    }
}
