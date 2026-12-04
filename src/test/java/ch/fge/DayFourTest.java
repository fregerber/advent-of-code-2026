package ch.fge;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DayFourTest {

    private static Path PATH_TO_INPUT;

    private final DayFour dayFour = new DayFour();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DayFourTest.class.getResource("/day-four-input.txt")).toURI());
    }

    @Test
    void countInstructions() throws Exception {
        var barcode = Files.readString(PATH_TO_INPUT);
        var result = dayFour.countInstructions(barcode);
        System.out.println("Required instructions: " + result);
    }

    @Test
    void countInstructionsSingleBarcode() throws Exception {
        var barcode = Files.readString(PATH_TO_INPUT);
        var result = dayFour.countInstructions(barcode.replace("\n", ""));
        System.out.println("Required instructions for single barcode: " + result);
    }
}
