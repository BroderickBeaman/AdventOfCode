package aoc2026.dec10;

public enum Path {
    PATH('.'),
    CRYSTAL('#'),
    ROBOT('@'),
    SHELTER('S');

    private final char character;

    Path(char character) {
        this.character = character;
    }

    public static Path fromChar(char in) {
        for (Path path : values()) {
            if (path.character == in) {
                return path;
            }
        }
        throw new IllegalArgumentException("Unsupported character: " + in);
    }
}
