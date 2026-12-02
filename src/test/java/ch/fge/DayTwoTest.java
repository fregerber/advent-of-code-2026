package ch.fge;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DayTwoTest {

    private static Path PATH_TO_INPUT;

    private final DayTwo dayTwo = new DayTwo();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DayOneTest.class.getResource("/day-two-input.txt")).toURI());
    }

    @Test
    void move() throws Exception {
        var way = Files.readString(PATH_TO_INPUT);
        var result = dayTwo.move(way);
        System.out.println("Traveled distance: " + result);
    }

    @Test
    void rearrangeAndMove() throws Exception {
        var way = Files.readString(PATH_TO_INPUT);
        var rearranged = dayTwo.rearrange(way);
        var result = dayTwo.move(rearranged);
        System.out.println("Traveled rearranged distance: " + result);
    }
}