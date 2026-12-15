package ch.fge;

import org.junit.jupiter.api.Test;

class DayFiveTest {

    private final DayFive dayFive = new DayFive();

    @Test
    void calculate() {
        var input = "[*7] [*8] [bksp] [0->1] [1->9] [oct] [8] [/2] [9]";
        var result = dayFive.calculatePart1(input, 3);
        System.out.println("Sum: " + result);
    }

    @Test
    void calculateAny() {
        var input = "[*7] [*8] [bksp] [0->1] [1->9] [oct] [8] [/2] [9]";
        var result = dayFive.calculatePart2(input);
        System.out.println("Sum any number: " + result);
    }
}