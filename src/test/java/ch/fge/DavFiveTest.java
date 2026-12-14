package ch.fge;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DavFiveTest {

    private static Path PATH_TO_INPUT;

    private final DavFive davFive = new DavFive();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DavFiveTest.class.getResource("/day-five-input.txt")).toURI());
    }

    @Test
    void calculate() throws Exception {
        var input = Files.readString(PATH_TO_INPUT);
        var result = davFive.calculate(input, 3);
        System.out.println("Sum: " + result);
    }

    @Test
    void calculateAny() throws Exception {
        var input = "[9] [*9] [/2] [1->9] [oct] [bksp]";
        var result = davFive.calculate(input, 12);
        System.out.println("Sum any number: " + result);
    }
}