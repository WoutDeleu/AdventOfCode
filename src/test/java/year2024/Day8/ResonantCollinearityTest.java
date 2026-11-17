package year2024.Day8;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class ResonantCollinearityTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 8, true);
    var result = ResonantCollinearity.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(14, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 8, true);
    var result = ResonantCollinearity.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(34, result);
  }
}
