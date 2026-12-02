package year2026.Day2;

import org.junit.jupiter.api.Test;
import utils.InputReader;

import static org.junit.Assert.*;

public class FulminatingFarmlandTest {
    @Test
    public void testPart1() {
        var input = InputReader.readLines(2026, 2, true).getFirst();
        var result = FulminatingFarmland.solvePart1(input);

        System.out.println("Part 1 result: " + result);
        assertEquals(16, result);
    }

    @Test
    public void testPart2() {
        var input = "rybryb";
        var result = FulminatingFarmland.solvePart2(input);

        System.out.println("Part 2 result: " + result);
        assertEquals(32, result);
    }
}
