package ch.fge;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DayNine {

    public long calculate(String input) {
        var grid = parse(input);
        grid.fixTiles();
        grid.print(System.out);
        return grid.printTimeMillis();
    }

    private Grid parse(String input) {
        var lines = input.split("\n");
        var height = lines.length;
        var width = lines[0].length();
        var result = new Tile[height][width];

        for (int y = 0; y < height; y++) {
            var line = lines[y];
            for (int x = 0; x < width; x++) {
                var c = line.charAt(x);
                result[y][x] = Tile.fromChar(c);
            }
        }
        return new Grid(result);
    }

    private static class Grid {

        private static final List<Tile> ABOVE_CONNECTORS = List.of(Tile.VERTICAL, Tile.ABOVE_LEFT, Tile.ABOVE_RIGHT);
        private static final List<Tile> LEFT_CONNECTORS = List.of(Tile.HORIZONTAL, Tile.ABOVE_LEFT, Tile.BELOW_LEFT);
        private static final List<Tile> RIGHT_CONNECTORS = List.of(Tile.HORIZONTAL, Tile.ABOVE_RIGHT, Tile.BELOW_RIGHT);
        private static final List<Tile> BELOW_CONNECTORS = List.of(Tile.VERTICAL, Tile.BELOW_LEFT, Tile.BELOW_RIGHT);

        private final Tile[][] tiles;

        public Grid(Tile[][] tiles) {
            this.tiles = tiles;
        }

        public void fixTiles() {
            while (true) {
                var fixes = fix();
                System.out.println("Fixed " + fixes + " tiles");
                if (fixes == 0) {
                    break;
                }
            }
        }

        private int fix() {
            int fixes = 0;
            for (int y = 0; y < height(); y++) {
                for (int x = 0; x < width(); x++) {
                    var tile = tileAt(y, x);
                    var fix = fixTile(y, x, tile);
                    if (tile != fix) {
                        tiles[y][x] = fix;
                        fixes++;
                    }
                }
            }
            return fixes;
        }

        public long printTimeMillis() {
            long result = 0;
            long factor;
            for (int x = 0; x < width(); x++) {
                factor = x * 1000L;
                for (int y = 0; y < height(); y++) {
                    factor++;
                    result += tiles[y][x].printTimeMillis() * factor;
                }
            }
            return result;
        }

        public void print(OutputStream stream) {
            try {
                for (var row : tiles) {
                    for (var type : row) {
                        stream.write(type.sympol());
                    }
                    stream.write('\n');
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        private int height() {
            return tiles.length;
        }

        private int width() {
            return tiles[0].length;
        }

        private Tile tileAt(int y, int x) {
            if (y < 0 || y >= height() || x < 0 || x >= width()) {
                return null;
            }
            return tiles[y][x];
        }

        private Tile fixTile(int y, int x, Tile tile) {
            if (tile != Tile.DAMAGED) {
                return tile;
            }

            var context = new Context(
                connectedTo(tileAt(y - 1, x), BELOW_CONNECTORS),
                connectedTo(tileAt(y, x - 1), RIGHT_CONNECTORS),
                connectedTo(tileAt(y, x + 1), LEFT_CONNECTORS),
                connectedTo(tileAt(y + 1, x), ABOVE_CONNECTORS)
            );

            if (context.numberOfConnected() == 2) {
                return context.findReplacement(tile, List.of(Connected.TRUE));
            }
            if (context.numberOfConnected() + context.numberOfPossibleConnected() == 2) {
                return context.findReplacement(tile, List.of(Connected.TRUE, Connected.UNKNOWN));
            }

            return tile;
        }

        private Connected connectedTo(Tile tile, List<Tile> connectors) {
            if (tile == null) {
                return Connected.FALSE;
            }
            if (tile == Tile.DAMAGED) {
                return Connected.UNKNOWN;
            }
            return connectors.contains(tile) ? Connected.TRUE : Connected.FALSE;
        }

    }

    private enum Tile {
        OBSTRUCTION('#', 0),
        DAMAGED('.', 0),
        VERTICAL('|', 2),
        HORIZONTAL('-', 3),
        BELOW_RIGHT('F', 5),
        BELOW_LEFT('7', 7),
        ABOVE_RIGHT('L', 11),
        ABOVE_LEFT('J', 13);

        private static final Map<Character, Tile> typesBySymbol;

        static {
            typesBySymbol = Arrays.stream(Tile.values())
                .collect(Collectors.toMap(Tile::sympol, Function.identity()));
        }

        public static Tile fromChar(char c) {
            return Optional.ofNullable(typesBySymbol.get(c)).orElseThrow();
        }

        private final char sympol;
        private final int printTimeMillis;

        Tile(char sympol, int printTimeMillis) {
            this.sympol = sympol;
            this.printTimeMillis = printTimeMillis;
        }

        public char sympol() {
            return sympol;
        }

        public int printTimeMillis() {
            return printTimeMillis;
        }
    }

    private enum Connected {
        TRUE, FALSE, UNKNOWN;

        public boolean anyOf(List<Connected> connecteds) {
            return connecteds.contains(this);
        }
    }

    private record Context(Connected above, Connected left, Connected right, Connected below) {

        public int numberOfConnected() {
            return (int) Stream.of(above, left, right, below).filter(Connected.TRUE::equals).count();
        }

        public int numberOfUnconnected() {
            return (int) Stream.of(above, left, right, below).filter(Connected.FALSE::equals).count();
        }

        public int numberOfPossibleConnected() {
            return (int) Stream.of(above, left, right, below).filter(Connected.UNKNOWN::equals).count();
        }

        private Tile findReplacement(Tile tile, List<Connected> connecteds) {
            if (above.anyOf(connecteds) && left.anyOf(connecteds)) {
                return Tile.ABOVE_LEFT;
            }
            if (above.anyOf(connecteds) && right.anyOf(connecteds)) {
                return Tile.ABOVE_RIGHT;
            }
            if (left.anyOf(connecteds) && right.anyOf(connecteds)) {
                return Tile.HORIZONTAL;
            }
            if (above.anyOf(connecteds) && below.anyOf(connecteds)) {
                return Tile.VERTICAL;
            }
            if (below.anyOf(connecteds) && left.anyOf(connecteds)) {
                return Tile.BELOW_LEFT;
            }
            if (below.anyOf(connecteds) && right.anyOf(connecteds)) {
                return Tile.BELOW_RIGHT;
            }
            throw new IllegalStateException("Cannot find replacement for tile " + tile);
        }
    }
}
