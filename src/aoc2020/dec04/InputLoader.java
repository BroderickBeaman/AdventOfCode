package aoc2020.dec04;

import framework.InputLoaderParent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InputLoader extends InputLoaderParent {
    public static List<Passport> loadPassports() {
        List<String> lines = loadLines();
        List<Passport> passports = new ArrayList<>();
        Map<String, String> tempMap = new HashMap<>();
        for (String line : lines) {
            if (line.isEmpty()) {
                passports.add(new Passport(tempMap));
                tempMap = new HashMap<>();
                continue;
            }
            String[] parts = line.split(" ");
            for (String part : parts) {
                String[] keyValue = part.split(":");
                tempMap.put(keyValue[0], keyValue[1]);
            }
        }
        passports.add(new Passport(tempMap));
        return passports;
    }
}
