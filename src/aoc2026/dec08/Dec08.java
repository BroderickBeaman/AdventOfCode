package aoc2026.dec08;

import framework.AOCParent;

public class Dec08 extends AOCParent {

    private final String seed = "abcde";
    private final int passwordStart = 59;
    private final int passwordLength = 8;

    @Override
    public void loadInput() {}

    @Override
    public void part1() {
        StringBuilder password = new StringBuilder(seed);

        int step = 0;
        while (password.length() < (passwordStart + passwordLength)) {
            String subString = password.substring(step, step + step + 1);
            String reversed = new StringBuilder(subString).reverse().toString();
            password.append(reversed);
            step++;
        }

        printSolution(password.substring(passwordStart, passwordStart + passwordLength));
    }

    @Override
    public void part2() {
        long passwordStartPt2 = passwordStart + 100000000000000L;
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < passwordLength; i++) {
            password.append(findCharInSeed(passwordStartPt2 + i));
        }
        printSolution(password.toString());
    }

    /**
     * Finds the position a characters came from over and over until we hit a spot on the seed
     * and then return the character on that seed
     * @param positionInPass The position in the final password
     * @return The character in that final position in the password
     */
    private char findCharInSeed(long positionInPass) {
        while (positionInPass >= seed.length()) {
            long positionAfterSeed = positionInPass - seed.length();
            long chunkNumber = ((long) Math.sqrt(8 * positionAfterSeed + 1) - 1) / 2;
            long positionInChunk = positionAfterSeed - chunkNumber * (chunkNumber + 1) / 2;
            positionInPass = 2 * chunkNumber - positionInChunk;
        }
        return seed.charAt((int) positionInPass);
    }
}
