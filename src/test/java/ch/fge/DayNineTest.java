package ch.fge;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DayNineTest {

    private static Path PATH_TO_INPUT;

    private final DayNine dayNine = new DayNine();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DayNineTest.class.getResource("/day-nine-input.txt")).toURI());
    }

    @Test
    void calculate() throws IOException {
        var barcode = Files.readString(PATH_TO_INPUT);
        var result = dayNine.calculate(barcode);
        System.out.println("Total print time: " + result);
    }
}