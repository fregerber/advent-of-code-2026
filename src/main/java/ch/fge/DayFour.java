package ch.fge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DayFour {

    private static final char UNKNOWN = '?';

    public int countInstructions(String input) {
        var lines = input.split("\n");
        return Arrays.stream(lines)
            .map(this::minRequiredInstructions)
            .mapToInt(Integer::intValue)
            .sum();
    }

    private int minRequiredInstructions(String line) {
        for (int i = 1; i <= line.length(); i++) {
            if (checkCode(line, i)) {
                return i;
            }
        }
        throw new IllegalStateException("No matching code found");
    }

    private boolean checkCode(String line, int length) {
        var parts = split(line, length);
        char[] code = String.valueOf(UNKNOWN).repeat(length).toCharArray();
        for (var part : parts) {
            for (int i = 0; i < part.length(); i++) {
                char p = part.charAt(i);
                if (p == UNKNOWN) {
                    continue;
                }
                char c = code[i];
                if (c != UNKNOWN && c != p) {
                    return false;
                }
                code[i] = p;
            }
        }
        return true;
    }

    private List<String> split(String line, int length) {
        var result = new ArrayList<String>();
        var inputLength = line.length();
        for (int i = 0; i < inputLength; i += length) {
            result.add(line.substring(i, Math.min(i + length, inputLength)));
        }
        return result;
    }
}
