package year2026.Day1;

import org.junit.jupiter.api.Test;
import utils.InputReader;

import static org.junit.Assert.*;

public class DustyShedTest {
    @Test
    public void testPart1() {
        var input = InputReader.readLines(2026, 1, true);
        int[] ids = input.stream().mapToInt(Integer::parseInt).toArray();
        var result = DustyShed.solvePart1(ids);

        System.out.println("Part 1 result: " + result);
        assertEquals(186276, result);
    }

    @Test
    public void testPart2() {
        var input = InputReader.readLines(2026, 1, true);
        int[] ids = input.stream().mapToInt(Integer::parseInt).toArray();
        var result = DustyShed.solvePart2(ids);

        System.out.println("Part 2 result: " + result);
        assertEquals(193050L, result);
    }
}
