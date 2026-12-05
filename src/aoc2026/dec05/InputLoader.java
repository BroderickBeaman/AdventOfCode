package aoc2026.dec05;

import framework.InputLoaderParent;

import java.util.List;
import java.util.regex.Pattern;

public class InputLoader extends InputLoaderParent {



    public static List<Button> loadButtons() {
        String buttonString = loadLines().getFirst();
        return Pattern.compile("\\[(.*?)]")
                .matcher(buttonString)
                .results()
                .map(m -> m.group(1))
                .map(Button::fromString)
                .toList();
    }
}
