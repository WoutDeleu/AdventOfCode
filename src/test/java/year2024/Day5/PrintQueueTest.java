package year2024.Day5;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class PrintQueueTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 5, true);
    var result = PrintQueue.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(143, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 5, true);
    var result = PrintQueue.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(123, result);
  }
}
