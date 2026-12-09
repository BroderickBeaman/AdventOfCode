package aoc2026.dec09;

import framework.utils.Direction;

import java.util.Set;

public enum Trace {
    OBSTRUCTION('#', Set.of(), 0),
    DAMAGED('.', Set.of(), 0),
    N_S('|', Set.of(Direction.N, Direction.S), 2),
    E_W('-', Set.of(Direction.E, Direction.W), 3),
    N_E('L', Set.of(Direction.N, Direction.E), 11),
    N_W('J', Set.of(Direction.N, Direction.W), 13),
    S_E('F', Set.of(Direction.S, Direction.E), 5),
    S_W('7', Set.of(Direction.S, Direction.W), 7);

    private final char character;
    private final Set<Direction> connects;
    private final long baseCost;

    Trace(Character character, Set<Direction> connects, long baseCost) {
        this.character = character;
        this.connects = connects;
        this.baseCost = baseCost;
    }

    public char getCharacter() {
        return character;
    }

    public Set<Direction> getConnects() {
        return connects;
    }

    public long getBaseCost() {
        return baseCost;
    }

    @Override
    public String toString() {
        return String.valueOf(character);
    }

    public static Trace fromChar(char in) {
        for (Trace trace : values()) {
            if (trace.character == in) {
                return trace;
            }
        }
        throw new IllegalArgumentException("Unsupported Character: " + in);
    }

    public static Trace fromSetOfDirections(Set<Direction> directions) {
        for (Trace trace : values()) {
            if (trace.connects.equals(directions)) {
                return trace;
            }
        }
        throw new IllegalArgumentException("No Trace connects the provided directions: " + directions);
    }
}
