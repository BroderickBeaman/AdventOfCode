package aoc2026.dec12;

import framework.InputLoaderParent;
import framework.utils.Coordinate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InputLoader extends InputLoaderParent {
    public static Map<Character, RoomTemplate> loadRoomMap() {
        List<String> lines = loadLines();
        State state = State.ID;
        int row = 0;
        Character id = null;
        Recursive recursive = null;
        Mundane mundane = null;
        Map<Character, RoomTemplate> roomMap = new HashMap<>();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isEmpty()) {
                continue;
            }
            switch (state) {
                case ID: {
                    id = line.charAt(6);
                    state = State.RECURSIVE;
                    break;
                }
                case RECURSIVE: {
                    if (row == 0) {
                        int size = line.length();
                        recursive = new Recursive(Character.class, size, size);
                    }
                    for (int col = 0; col < recursive.cols(); col++) {
                        recursive.set(line.charAt(col), new Coordinate(row, col));
                    }
                    row++;
                    if (row == recursive.rows()) {
                        row = 0;
                        state = State.MUNDANE;
                    }
                    break;
                }
                case MUNDANE: {
                    if (row == 0) {
                        int size = line.length();
                        mundane = new Mundane(Path.class, size, size);
                    }
                    for (int col = 0; col < recursive.cols(); col++) {
                        mundane.set(Path.fromChar(line.charAt(col)), new Coordinate(row, col));
                    }
                    row++;
                    if (row == mundane.rows()) {
                        row = 0;
                        state = State.ID;
                        RoomTemplate template = new RoomTemplate(id, recursive, mundane);
                        roomMap.put(template.id(), template);
                    }
                    break;
                }
            }
        }
        return roomMap;
    }

    private enum State {
        ID,
        RECURSIVE,
        MUNDANE
    }
}
