package year2024.Day1;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class HistorianHysteriaTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 1, true);
    var result = HistorianHysteria.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(11, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 1, true);
    var result = HistorianHysteria.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(31, result);
  }
}
