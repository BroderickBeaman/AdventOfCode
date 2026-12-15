package aoc2020.dec04;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Passport extends HashMap<String, String> {

    private static final Set<String> REQUIRED_KEYS = Set.of(
            "byr",
            "iyr",
            "eyr",
            "hgt",
            "hcl",
            "ecl",
            "pid"
    );

    private static final Set<String> VALID_EYE_COLOURS = Set.of(
            "amb",
            "blu",
            "brn",
            "gry",
            "grn",
            "hzl",
            "oth"
    );

    public Passport(Map<? extends String, ? extends String> m) {
        super(m);
    }

    public boolean isValidP1() {
        return keySet().containsAll(REQUIRED_KEYS);
    }

    public boolean isValidP2() {
        return birthYearValid() &&
                issueYearValid() &&
                expirationValid() &&
                heightValid() &&
                hairColourValid() &&
                eyeColourValid() &&
                passportIdValid();
    }

    private boolean birthYearValid() {
        if (!containsKey("byr")) {
            return false;
        }
        String byr = get("byr");
        try {
            long birthYear = Long.parseLong(byr);
            return birthYear >= 1920 && birthYear <= 2002;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean issueYearValid() {
        if (!containsKey("iyr")) {
            return false;
        }
        String iyr = get("iyr");
        try {
            long issueYear = Long.parseLong(iyr);
            return issueYear >= 2010 && issueYear <= 2020;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean expirationValid() {
        if (!containsKey("eyr")) {
            return false;
        }
        String eyr = get("eyr");
        try {
            long expiration = Long.parseLong(eyr);
            return expiration >= 2020 && expiration <= 2030;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean heightValid() {
        if (!containsKey("hgt")) {
            return false;
        }
        String hgt = get("hgt");

        if (hgt.endsWith("cm")) {
            try {
                long height = Long.parseLong(hgt.substring(0, hgt.length() - 2));
                return height >= 150 && height <= 193;
            } catch (Exception e) {
                return false;
            }
        }

        if (hgt.endsWith("in")) {
            try {
                long height = Long.parseLong(hgt.substring(0, hgt.length() - 2));
                return height >= 59 && height <= 76;
            } catch (Exception e) {
                return false;
            }
        }
        return false;
    }

    private boolean hairColourValid() {
        if (!containsKey("hcl")) {
            return false;
        }
        return get("hcl").matches("^#[0-9a-f]{6}$");
    }

    private boolean eyeColourValid() {
        if (!containsKey("ecl")) {
            return false;
        }
        return VALID_EYE_COLOURS.contains(get("ecl"));
    }

    private boolean passportIdValid() {
        if (!containsKey("pid")) {
            return false;
        }
        String pid = get("pid");
        try {
            Long.parseLong(pid);
            return pid.length() == 9;
        } catch (Exception e) {
            return false;
        }
    }
}
