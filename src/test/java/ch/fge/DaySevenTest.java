package ch.fge;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DaySevenTest {

    private static Path PATH_TO_INPUT;

    private final DaySeven daySeven = new DaySeven();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DaySixTest.class.getResource("/day-seven-input.txt")).toURI());
    }

    @Test
    void coordinatesOfShovel() throws IOException {
        var input = Files.readString(PATH_TO_INPUT);
        var result = daySeven.coordinatesOfObject(input, "SHOVEL");
        System.out.println("Coordinates of shovel: " + result);
    }

    @Test
    void coordinatesOfX() throws IOException {
        var input = Files.readString(PATH_TO_INPUT);
        var result = daySeven.coordinatesOfObject(input, "X");
        System.out.println("Coordinates of X: " + result);
    }
}