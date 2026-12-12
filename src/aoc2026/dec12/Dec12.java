package aoc2026.dec12;

import framework.AOCParent;

import java.util.HashMap;
import java.util.Map;

public class Dec12 extends AOCParent {

    private Map<Character, RoomTemplate> roomMap;

    @Override
    public void loadInput() {
        roomMap = InputLoader.loadRoomMap();
    }

    @Override
    public void part1() {
        final int LAYERS = 9;
        Map<Character, Map<Through, Long>> distancesThrough = new HashMap<>();
        for (RoomTemplate roomTemplate : roomMap.values()) {
            distancesThrough.put(roomTemplate.id(), roomTemplate.mundane().distancesThrough());
        }

        for (int i = 0; i < LAYERS; i++) {
            Map<Character, Map<Through, Long>> nextDistanceMap = new HashMap<>();
            for (RoomTemplate roomTemplate : roomMap.values()) {
                nextDistanceMap.put(roomTemplate.id(), roomTemplate.recursive().distancesThrough(distancesThrough));
            }
            distancesThrough = nextDistanceMap;
        }
        printSolution(distancesThrough.get('T').get(Through.EW));
    }

    @Override
    public void part2() {

    }
}
