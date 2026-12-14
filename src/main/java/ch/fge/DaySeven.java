package ch.fge;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class DaySeven {

    public Coordinate coordinatesOfObject(String input, String name) {
        var lines = input.split("\n");
        var context = new Context(Arrays.stream(lines)
            .map(this::parse)
            .toList());

        return context.calculate(name);
    }

    private Instruction parse(String line) {
        var parts = line.split("is");
        var position = parts[0].trim();
        var command = parts[1].trim();

        if (command.startsWith("at")) {
            var coordinate = Coordinate.of(command.replace("at", "").trim());
            return new AtInstruction(position, coordinate);
        }

        if (command.contains("from")) {
            var cmds = command.split("from");
            var coordinate = Coordinate.of(cmds[0].trim());
            var from = cmds[1].trim();
            return new FromInstruction(position, coordinate, from);
        }

        if (command.startsWith("between")) {
            var cmds = command.replace("between", "").trim().split("and");
            return new BetweenInstruction(position, cmds[0].trim(), cmds[1].trim());
        }

        throw new IllegalArgumentException("Unknown command: " + line);
    }

    public record Coordinate(int x, int y) {

        static Coordinate of(String input) {
            var parts = input.split(",");
            return new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }
    }

    private class Context {

        private final List<Instruction> instructions;
        private final Deque<Instruction> path = new ArrayDeque<>();

        public Context(List<Instruction> instructions) {
            this.instructions = instructions;
        }

        private Coordinate calculate(String name) {
            var entries = instructions.stream()
                .filter(entry -> entry.isKnown(name))
                .filter(entry -> !path.contains(entry))
                .toList();

            Coordinate result = null;
            for (var entry : entries) {
                try {
                    result = calculate(name, entry);
                } catch (Exception e) {
                    // ignore and try next entry
                }
            }
            return result;
        }

        private Coordinate calculate(String name, Instruction instruction) {
            path.push(instruction);
            var result = switch (instruction) {
                case AtInstruction at -> at.coordinate;
                case FromInstruction from -> {
                    if (from.position().equals(name)) {
                        yield from.coordinate(calculate(from.from()));
                    }
                    if (from.from().equals(name)) {
                        yield from.coordinateFrom(calculate(from.position()));
                    }
                    throw new IllegalStateException("Instruction " + instruction + " does not match name " + name);
                }
                case BetweenInstruction between -> {
                    if (between.position().equals(name)) {
                        yield between.coordinate(calculate(between.from()), calculate(between.to()));
                    }
                    if (between.from().equals(name)) {
                        yield between.coordinateFrom(calculate(between.position()), calculate(between.to()));
                    }
                    if (between.to().equals(name)) {
                        yield between.coordinateTo(calculate(between.position()), calculate(between.from()));
                    }
                    throw new IllegalStateException("Instruction " + instruction + " does not match name " + name);
                }
                default -> throw new IllegalArgumentException("Unknown instruction " + instruction);
            };
            path.pop();

            return result;
        }
    }

    private interface Instruction {

        String position();

        boolean isKnown(String position);
    }

    private record AtInstruction(String position, Coordinate coordinate) implements Instruction {

        @Override
        public boolean isKnown(String position) {
            return this.position.equals(position);
        }
    }

    private record FromInstruction(String position, Coordinate movement, String from) implements Instruction {

        public Coordinate coordinate(Coordinate from) {
            return new Coordinate(from.x() + movement.x(), from.y() + movement.y());
        }

        public Coordinate coordinateFrom(Coordinate pos) {
            return new Coordinate(pos.x() - movement.x(), pos.y() - movement.y());
        }

        @Override
        public boolean isKnown(String position) {
            return this.position.equals(position) || this.from.equals(position);
        }
    }

    private record BetweenInstruction(String position, String from, String to) implements Instruction {

        public Coordinate coordinate(Coordinate from, Coordinate to) {
            int x = (to.x() - from.x()) / 2;
            int y = (to.y() - from.y()) / 2;
            return new Coordinate(from.x() + x, from.y() + y);
        }

        public Coordinate coordinateFrom(Coordinate pos, Coordinate to) {
            int x = pos.x() - to.x();
            int y = pos.y() - to.y();
            return new Coordinate(pos.x() + x, pos.y() + y);
        }

        public Coordinate coordinateTo(Coordinate pos, Coordinate from) {
            int x = from.x() - pos.x();
            int y = from.y() - pos.y();
            return new Coordinate(pos.x() - x, pos.y() - y);
        }

        @Override
        public boolean isKnown(String position) {
            return this.position().equals(position) || this.from.equals(position) || this.to.equals(position);
        }
    }
}
