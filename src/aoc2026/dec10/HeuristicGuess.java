package aoc2026.dec10;

import framework.utils.Coordinate;

import java.util.List;

public record HeuristicGuess(List<Coordinate> robots, long steps, long heuristicScore) implements Comparable<HeuristicGuess> {
    @Override
    public int compareTo(HeuristicGuess o) {
        return Long.compare(this.heuristicScore, o.heuristicScore);
    }
}
