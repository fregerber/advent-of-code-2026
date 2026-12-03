package ch.fge;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DayThreeTest {

    private static Path PATH_TO_INPUT;

    private final DayThree dayThree = new DayThree();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DayThreeTest.class.getResource("/day-three-input.txt")).toURI());
    }

    @Test
    void countSquares() throws IOException {
        var map = Files.readString(PATH_TO_INPUT);
        var result = dayThree.countSquares(map, false);
        System.out.println("Squares: " + result);
    }

    @Test
    void countSquaresIncludeRotated() throws IOException {
        var map = Files.readString(PATH_TO_INPUT);
        var result = dayThree.countSquares(map, true);
        System.out.println("Squares including rotated: " + result);
    }
}