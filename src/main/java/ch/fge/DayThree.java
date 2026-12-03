package ch.fge;

import java.util.Arrays;

public class DayThree {

    public int countSquares(String input, boolean includeRotated) {
        var map = new Map(input);
        int result = 0;

        for (int x = 0; x < map.cols; x++) {
            for (int y = 0; y < map.rows; y++) {
                if (includeRotated) {
                    result += countAllSquaresOfLine(x, y, map);
                } else {
                    result += countSquaresOfLine(x, y, map);
                }
            }
        }

        return result;
    }

    private int countSquaresOfLine(int col, int row, Map map) {
        if (!map.isTree(row, col)) {
            return 0;
        }

        int result = 0;
        for (int i = 1; col + i < map.cols; i++) {
            if (map.isTree(row, col + i)
                && map.isTree(row + i, col)
                && map.isTree(row + i, col + i)
            ) {
                result++;
            }
        }

        return result;
    }

    private int countAllSquaresOfLine(int col, int row, Map map) {
        if (!map.isTree(row, col)) {
            return 0;
        }

        int result = 0;
        for (int i = 1; col + i < map.cols; i++) {
            for (int j = 0; j < map.rows; j++) {
                if (map.isTree(row + j, col + i)
                    && map.isTree(row + i, col - j)
                    && map.isTree(row + i + j, col + i - j)
                ) {
                    result++;
                }
            }
        }

        return result;
    }

    public static class Map {

        private static final char TREE = '#';

        private final char[][] chars;
        private final int rows;
        private final int cols;

        public Map(String input) {
            this.chars = createMap(input);
            this.rows = chars.length;
            this.cols = chars[0].length;
        }

        public boolean isTree(int row, int col) {
            if (row < 0 || row >= rows || col < 0 || col >= cols) {
                return false;
            }
            return chars[row][col] == TREE;
        }

        private char[][] createMap(String input) {
            var lines = input.split("\n");
            return Arrays.stream(lines)
                .map(String::toCharArray)
                .toArray(char[][]::new);
        }
    }
}
