package aoc2026.dec12;

public enum Path {
    WALL('#'),
    EMPTY('.');

    private final char value;

    Path(Character value) {
        this.value = value;
    }

    public static Path fromChar(char in) {
        for (Path path : values()) {
            if (path.value == in) {
                return path;
            }
        }
        throw new IllegalArgumentException("Unsupported character: " + in);
    }

    @Override
    public String toString() {
        return value + "";
    }
}
