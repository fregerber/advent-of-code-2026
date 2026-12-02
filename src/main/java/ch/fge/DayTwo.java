package ch.fge;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class DayTwo {

    private static final String WAYPOINTS = "roygbv";

    public String rearrange(String input) {
        Map<Character, Long> countByChar = input.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(o -> o, Collectors.counting()));

        char position = WAYPOINTS.charAt(0);
        var remaining = new ArrayList<>(countByChar.keySet());
        var rearranged = new ArrayList<Character>();

        while (!remaining.isEmpty()) {
            Character next = farfarAwayChar(position, remaining);
            rearranged.add(next);
            remaining.remove(next);
            position = next;
        }

        return rearranged.stream()
            .map(c -> String.valueOf(c).repeat(countByChar.get(c).intValue()))
            .collect(Collectors.joining());
    }

    public int move(String input) {
        int distance = 0;
        char position = WAYPOINTS.charAt(0);

        var chars = input.toCharArray();
        for (char c : chars) {
            distance += distance(position, c);
            position = c;
        }

        return distance;
    }

    private int distance(char from, char to) {
        int fromIndex = WAYPOINTS.indexOf(from);
        int toIndex = WAYPOINTS.indexOf(to);
        if (fromIndex == -1 || toIndex == -1) {
            throw new IllegalArgumentException("Invalid input: " + from + " to " + to);
        }
        toIndex = toIndex <= fromIndex ? toIndex + WAYPOINTS.length() : toIndex;
        return toIndex - fromIndex;
    }

    private char farfarAwayChar(char from, List<Character> waypoints) {
        int max = 0;
        Character result = null;
        for (var c : waypoints) {
            var distance = distance(from, c);
            if (distance > max) {
                max = distance;
                result = c;
            }
        }
        return Objects.requireNonNull(result);
    }
}
