package aoc2020.dec03;

public enum Hill {
    EMPTY('.'),
    TREE('#');

    private char value;

    Hill(char value) {
        this.value = value;
    }

    public static Hill fromChar(char in) {
        for (Hill hill : values()) {
            if (hill.value == in) {
                return hill;
            }
        }
        throw new IllegalArgumentException("Unsupported Hill: " + in);
    }
}
