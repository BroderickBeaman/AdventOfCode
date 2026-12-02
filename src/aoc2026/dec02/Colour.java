package aoc2026.dec02;

public enum Colour {
    RED(1),
    VIOLET(6),
    BLUE(5),
    GREEN(4),
    YELLOW(3),
    ORANGE(2);

    private final int position;

    Colour(int position) {
        this.position = position;
    }

    public int distanceTo(Colour other) {
        int distance = other.position - this.position;
        if (distance < 1) {
            distance += 6;
        }
        return distance;
    }

    public static Colour fromChar(char in) {
        return switch (in) {
            case 'r' -> RED;
            case 'o' -> ORANGE;
            case 'y' -> YELLOW;
            case 'g' -> GREEN;
            case 'b' -> BLUE;
            case 'v' -> VIOLET;
            default -> throw new IllegalArgumentException("Unsupported colour");
        };
    }
}
