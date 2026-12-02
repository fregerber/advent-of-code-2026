package ch.fge;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DayOneTest {

    private static Path PATH_TO_INPUT;

    private final DayOne dayOne = new DayOne();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DayOneTest.class.getResource("/day-one-input.txt")).toURI());
    }

    @Test
    void multiplyMostCommonIds() throws Exception {
        var ids = Files.readAllLines(PATH_TO_INPUT).stream().map(Integer::parseInt).toList();
        var result = dayOne.multiplyIds(ids, true);
        System.out.println("Result most common: " + result);
    }

    @Test
    void multiplyLeastCommonIds() throws Exception {
        var ids = Files.readAllLines(PATH_TO_INPUT).stream().map(Integer::parseInt).toList();
        var result = dayOne.multiplyIds(ids, false);
        System.out.println("Result least common: " + result);
    }
}
