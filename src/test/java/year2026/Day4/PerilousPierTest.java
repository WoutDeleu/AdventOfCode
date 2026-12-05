package year2026.Day4;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class PerilousPierTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2026, 4, true);
    var result = PerilousPier.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(16, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2026, 4, true);
    var result = PerilousPier.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    // TODO: Update expected value
    // assertEquals(expectedValue, result);
  }
}
