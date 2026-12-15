package ch.fge;

import org.junit.jupiter.api.Test;

class DayEightTest {

    private static final String SEED = "thbdfwsv";
    private static final long OFFSET = 100000000000000L;
    private static final int START = 1458;
    private static final int LENGTH = 16;

    private final DayEight dayEight = new DayEight();

    @Test
    void password() {
        var result = dayEight.password(SEED, START, LENGTH);
        System.out.println("Password: " + result);
    }

    @Test
    void passwordWithStartOffset() {
        var result = dayEight.password("abcde", 0, 60, 8);
        System.out.println("Password with offset: " + result);
    }
}