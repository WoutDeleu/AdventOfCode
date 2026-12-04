package year2026.Day3;

import org.junit.jupiter.api.Test;
import utils.InputReader;

import static org.junit.Assert.*;

public class FoggyForestTest {
    @Test
    public void testPart1() {
        var input = InputReader.readLines(2026, 3, true);
        var result = FoggyForest.solvePart1(FoggyForest.convertInputToMap(input));

        System.out.println("Part 1 result: " + result);
        assertEquals(91, result);
    }

    @Test
    public void testPart2() {
        var input = InputReader.readLines(2026, 3, true);
        var result = FoggyForest.solvePart2(FoggyForest.convertInputToMap(input));

        System.out.println("Part 2 result: " + result);
        assertEquals(196, result);
    }
}
