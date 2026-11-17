package year2024.Day6;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class GuardGallivantTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 6, true);
    var result = GuardGallivant.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(41, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 6, true);
    var result = GuardGallivant.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(6, result);
  }
}
