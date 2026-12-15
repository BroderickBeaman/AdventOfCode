package aoc2020.dec05;

public record BoardingPass(String instruction) {

    public long seatId() {
        String rowInst = instruction.substring(0, 7);
        String colInst = instruction.substring(7);

        Range rowRange = new Range(0, 127);
        for (char character : rowInst.toCharArray()) {
            boolean low = character == 'F';
            long size = rowRange.size();
            rowRange = low ? new Range(rowRange.low, rowRange.high - (size / 2))
                    : new Range(rowRange.high - (size / 2) + 1, rowRange.high);
        }
        long row = rowRange.low;

        Range colRange = new Range(0, 7);
        for (char character : colInst.toCharArray()) {
            boolean low = character == 'L';
            long size = colRange.size();
            colRange = low ? new Range(colRange.low, colRange.high - (size / 2))
                    : new Range(colRange.high - (size / 2) + 1, colRange.high);
        }
        long col = colRange.low;

        return (8 * row) + col;
    }

    private record Range(long low, long high) {
        long size() {return high - low + 1;}
    }
}
