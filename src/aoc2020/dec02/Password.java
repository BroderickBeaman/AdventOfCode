package aoc2020.dec02;

public record Password(long freqLow, long freqHigh, char policyChar, String password) {
    public boolean isValidP1() {
        long characterCount = 0;
        for (char character : password.toCharArray()) {
            if (character == policyChar) {
                characterCount++;
            }
        }
        return characterCount >= freqLow && characterCount <= freqHigh;

    }

    public boolean isValidP2() {
        int characterCount = 0;
        int lowCharPos = Math.toIntExact(freqLow - 1);
        int highCharPos = Math.toIntExact(freqHigh - 1);

        if (lowCharPos >= 0 && lowCharPos < password.length() && password.charAt(lowCharPos) == policyChar) {
            characterCount++;
        }

        if (highCharPos >= 0 && highCharPos < password.length() && password.charAt(highCharPos) == policyChar) {
            characterCount++;
        }

        return characterCount == 1;
    }

    public static Password fromString(String in) {
        String[] parts = in.split(" ");
        String[] range = parts[0].split("-");
        long freqLow = Long.parseLong(range[0]);
        long freqHigh = Long.parseLong(range[1]);
        char policyChar = parts[1].charAt(0);
        String password = parts[2];
        return new Password(freqLow, freqHigh, policyChar, password);
    }
}
