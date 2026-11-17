package year2024.Day3;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class MullItOverTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 3, true);
    var result = MullItOver.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(161, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 3, true);
    var result = MullItOver.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(1, result);
  }
}
