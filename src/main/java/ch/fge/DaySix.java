package ch.fge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DaySix {

    public int findMiddleOfGrid(String input) {
        var connections = parseInput(input);
        var grid = createGrid(connections);
        return middleOfGrid(grid);
    }

    public Coordinate findCoordinateOfLight(String input, Map<Integer, Coordinate> orientation, int id) {
        var connections = parseInput(input);
        var grid = createGrid(connections);
        var adjustedGrid = adjustOrientation(grid, orientation);
        var coordinate = findCoordinate(adjustedGrid, id);

        var first = orientation.keySet().stream().findFirst().orElseThrow();
        var firstCoordinate = findCoordinate(adjustedGrid, first);
        var translationX = orientation.get(first).x() - firstCoordinate.x();
        var translationY = orientation.get(first).y() - firstCoordinate.y();

        return new Coordinate(
            coordinate.x() + translationX,
            coordinate.y() + translationY
        );
    }

    private List<Connection> parseInput(String input) {
        var connections = new HashMap<Integer, List<Integer>>();
        for (var line : input.split("\n")) {
            var parts = line.split("-");
            var from = Integer.parseInt(parts[0]);
            var tos = Arrays.stream(parts[1].split(","))
                .map(Integer::parseInt)
                .toList();

            connections.computeIfAbsent(from, _ -> new ArrayList<>()).addAll(tos);
            tos.forEach(to -> connections.computeIfAbsent(to, _ -> new ArrayList<>()).add(from));
        }
        return connections.entrySet().stream()
            .map(entry -> new Connection(entry.getKey(), entry.getValue()))
            .toList();
    }

    private int[][] createGrid(List<Connection> connections) {
        var size = gridSize(connections);
        int[][] grid = new int[size][size];
        var remaining = new ArrayList<>(connections);

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                var top = y == 0 ? null : grid[y - 1][x];
                var left = x == 0 ? null : grid[y][x - 1];
                var connection = findConnection(remaining, top, left);
                grid[y][x] = connection.from();
                remaining.remove(connection);
            }
        }

        return grid;
    }

    private int middleOfGrid(int[][] grid) {
        return grid[grid.length / 2][grid.length / 2];
    }

    private int[][] adjustOrientation(int[][] grid, Map<Integer, Coordinate> orientation) {
        var adjusted = grid.clone();
        for (int i = 0; i < 4; i++) {
            if (correctOrientation(adjusted, orientation)) {
                return adjusted;
            }
            adjusted = rotate(adjusted);
        }

        adjusted = flip(grid, false);
        for (int i = 0; i < 4; i++) {
            if (correctOrientation(adjusted, orientation)) {
                return adjusted;
            }
            adjusted = rotate(adjusted);
        }

        adjusted = flip(grid, true);
        for (int i = 0; i < 4; i++) {
            if (correctOrientation(adjusted, orientation)) {
                return adjusted;
            }
            adjusted = rotate(adjusted);
        }

        throw new IllegalArgumentException("Cannot adjust orientation");
    }

    private int[][] flip(int[][] grid, boolean leftToRight) {
        int[][] result = new int[grid.length][grid.length];
        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid.length; x++) {
                if (leftToRight) {
                    result[y][x] = grid[y][grid.length - 1 - x];
                } else {
                    result[y][x] = grid[grid.length - 1 - y][x];
                }
            }
        }
        return result;
    }

    private int[][] rotate(int[][] grid) {
        int[][] result = new int[grid.length][grid.length];
        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid.length; x++) {
                result[grid.length - 1 - x][y] = grid[y][x];
            }
        }
        return result;
    }

    private int gridSize(List<Connection> connections) {
        var sqrt = Math.sqrt(connections.size());
        if (sqrt % 1 != 0) {
            throw new IllegalArgumentException("Number of connections must be a perfect square");
        }
        return (int) sqrt;
    }

    private Coordinate findCoordinate(int[][] grid, int id) {
        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid.length; x++) {
                if (grid[y][x] == id) {
                    return new Coordinate(x, y);
                }
            }
        }
        throw new IllegalArgumentException("ID not found in grid");
    }

    private boolean correctOrientation(int[][] grid, Map<Integer, Coordinate> orientation) {
        var first = orientation.keySet().stream().findFirst().orElseThrow();
        var firstCoordinate = findCoordinate(grid, first);
        var translationX = orientation.get(first).x() - firstCoordinate.x();
        var translationY = orientation.get(first).y() - firstCoordinate.y();

        for (var entry : orientation.entrySet()) {
            var coordinate = findCoordinate(grid, entry.getKey());
            if (translationX != entry.getValue().x() - coordinate.x() || translationY != entry.getValue().y() - coordinate.y()) {
                return false;
            }
        }
        return true;
    }

    private Connection findConnection(List<Connection> connections, Integer top, Integer left) {
        return connections.stream()
            .filter(connection -> connection.connectsTo(top, left))
            .findAny()
            .orElseThrow();
    }

    public record Coordinate(int x, int y) {

    }

    private record Connection(Integer from, List<Integer> tos) {

        public int size() {
            return tos.size();
        }

        public boolean connectsTo(Integer top, Integer left) {
            if (top == null && left == null) {
                return tos.size() == 2;
            }
            if (top == null || left == null) {
                var other = top == null ? left : top;
                return tos.size() <= 3 && tos.contains(other);
            }
            return tos.contains(left) && tos.contains(top);
        }
    }
}
