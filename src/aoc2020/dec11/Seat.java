package aoc2020.dec11;

public enum Seat {
    EMPTY('L'),
    OCCUPIED('#'),
    FLOOR('.');

    private final char value;

    Seat(char value) {
        this.value = value;
    }

    public static Seat fromChar(char in) {
        for (Seat seat : values()) {
            if (seat.value == in) {
                return seat;
            }
        }
        throw new IllegalArgumentException("Not a valid seat value: " + in);
    }

    @Override
    public String toString() {
        return value + "";
    }
}
