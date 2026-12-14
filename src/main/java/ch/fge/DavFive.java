package ch.fge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class DavFive {

    public int calculate(String input, int numberOfCombinations) {
        var commands = Arrays.stream(input.split(" "))
            .map(this::parse)
            .toList();

        return variations(commands, numberOfCombinations)
            .map(combination -> combination.calculate(combination.commands()))
            .distinct()
            .mapToInt(Integer::intValue)
            .sum();
    }

    public int calculate(String input) {
        var commands = Arrays.stream(input.split(" "))
            .map(this::parse)
            .toList();

        return calculate(input, commands.size());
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

    private record Combination(List<Command> commands) {

        public int calculate(List<Command> commands) {
            int value = 0;
            for (var command : commands) {
                int result = command.execute(value);
                boolean exceedsDigitsLimit = String.valueOf(result).length() > 4;
                if (exceedsDigitsLimit) {
                    return value;
                }
                value = result;
            }
            return value;
        }
    }

    private interface Command {

        int execute(int value);
    }

    private record Append(int number) implements Command {

        @Override
        public int execute(int value) {
            return Integer.parseInt(String.valueOf(value) + String.valueOf(number));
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
