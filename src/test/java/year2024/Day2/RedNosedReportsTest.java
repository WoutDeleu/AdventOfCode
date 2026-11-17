package year2024.Day2;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class RedNosedReportsTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 2, true);
    var result = RedNosedReports.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(2, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 2, true);
    var result = RedNosedReports.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(4, result);
  }
}
