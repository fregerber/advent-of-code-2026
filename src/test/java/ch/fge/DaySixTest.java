package ch.fge;

import ch.fge.DaySix.Coordinate;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class DaySixTest {

    private static Path PATH_TO_INPUT;

    private final DaySix daySix = new DaySix();

    @BeforeAll
    static void beforeAll() throws URISyntaxException {
        PATH_TO_INPUT = Path.of(Objects.requireNonNull(DaySixTest.class.getResource("/day-six-input.txt")).toURI());
    }

    @Test
    void findMiddleOfGrid() throws Exception {
        var input = Files.readString(PATH_TO_INPUT);
        var result = daySix.findMiddleOfGrid(input);
        System.out.println("Middle of grid: " + result);
    }

    @Test
    void findCoordinateOfLight() throws Exception {
        var input = Files.readString(PATH_TO_INPUT);
        var orientation = Map.of(
            1, new Coordinate(47,30),
            2, new Coordinate(29,59),
            3, new Coordinate(56,35)
        );
        var id = 2026;
        var coordinate = daySix.findCoordinateOfLight(input, orientation, id);
        System.out.println("Coordinate of " + id + ": " + coordinate);
    }
}