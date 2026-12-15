package ch.fge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class DayFive {

    public static final int DISPLAY_MAX = 9999;

    public int calculatePart1(String input, int numberOfCombinations) {
        var commands = Arrays.stream(input.split(" "))
            .map(this::parse)
            .toList();

        return variations(commands, numberOfCombinations)
            .map(Combination::calculate)
            .distinct()
            .mapToInt(Integer::intValue)
            .sum();
    }

    private Stream<Combination> variations(List<Command> commands, int numberOfCombinations) {
        int[] numbers = new int[numberOfCombinations];
        return Stream.iterate(0, i -> i < Math.pow(commands.size(), numberOfCombinations), i -> i + 1)
            .map(i -> {
                var combination = new Combination(Arrays.stream(numbers).mapToObj(commands::get).toList());
                for (int j = 0; j < numberOfCombinations; j++) {
                    if (numbers[j] < commands.size() - 1) {
                        numbers[j] += 1;
                        break;
                    }
                    numbers[j] = 0;
                }
                return combination;
            });
    }

    public int calculatePart2(String input) {
        return calculate(input, null);
    }

    private int calculate(String input, Integer maxDepth) {
        var commands = Arrays.stream(input.split(" "))
            .map(this::parse)
            .toList();

        var context = new Context(commands, maxDepth);
        calculate(new Combination(List.of()), context);
        return context.sum();
    }

    private void calculate(Combination combination, Context context) {
        var result = combination.calculate();
        if (result > DISPLAY_MAX || context.contains(result)) {
            return;
        }
        context.add(result);

        if (context.maxDepthReached()) {
            return;
        }
        context.commands().forEach(command -> {
            context.push();
            calculate(combination.append(command), context);
            context.pop();
        });
    }

    private Command parse(String input) {
        if (!input.startsWith("[") && !input.endsWith("]")) {
            throw new IllegalArgumentException("Command must be enclosed in square brackets");
        }
        var command = input.substring(1, input.length() - 1);
        if (command.equals("oct")) {
            return new Octal();
        }
        if (command.equals("bksp")) {
            return new Backspace();
        }
        if (command.startsWith("*")) {
            return new Multiply(Integer.parseInt(command.substring(1)));
        }
        if (command.startsWith("/")) {
            return new Divide(Integer.parseInt(command.substring(1)));
        }
        if (command.contains("->")) {
            var parts = command.split("->");
            return new Replace(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }
        return new Append(Integer.parseInt(command));
    }

    private record Combination(List<Command> commands) {

        public int calculate() {
            int value = 0;
            for (var command : commands) {
                value = command.execute(value);
            }
            return value;
        }

        public Combination append(Command command) {
            return new Combination(Stream.concat(commands.stream(), Stream.of(command)).toList());
        }
    }

    private static class Context {

        private final List<Command> commands;
        private final Integer maxDepth;
        private final List<Integer> results = new ArrayList<>();
        private Integer depth = 0;

        public Context(List<Command> commands, Integer maxDepth) {
            this.commands = commands;
            this.maxDepth = maxDepth;
        }

        public List<Command> commands() {
            return commands;
        }

        public boolean contains(int result) {
            return results.contains(result);
        }

        public void add(int result) {
            results.add(result);
        }

        public int sum() {
            return results.stream().mapToInt(Integer::intValue).sum();
        }

        public void push() {
            depth++;
        }

        public void pop() {
            depth--;
        }

        public boolean maxDepthReached() {
            return maxDepth != null && depth >= maxDepth;
        }
    }

    private interface Command {

        int execute(int value);
    }

    private record Append(int number) implements Command {

        @Override
        public int execute(int value) {
            return Integer.parseInt(value + String.valueOf(number));
        }
    }

    private record Multiply(int number) implements Command {

        @Override
        public int execute(int value) {
            return value * number;
        }
    }

    private record Divide(int number) implements Command {

        @Override
        public int execute(int value) {
            if (number == 0) {
                throw new IllegalArgumentException("Division by zero is not allowed");
            }
            return value / number;
        }
    }

    private record Replace(int target, int replacement) implements Command {

        @Override
        public int execute(int value) {
            return Integer.parseInt(String.valueOf(value)
                .replace(String.valueOf(target), String.valueOf(replacement)));
        }
    }

    private record Octal() implements Command {

        @Override
        public int execute(int value) {
            return Integer.parseInt(Integer.toOctalString(value));
        }
    }

    private record Backspace() implements Command {

        @Override
        public int execute(int value) {
            String valueStr = String.valueOf(value);
            if (valueStr.length() > 1) {
                return Integer.parseInt(valueStr.substring(0, valueStr.length() - 1));
            } else {
                return 0;
            }
        }
    }
}
