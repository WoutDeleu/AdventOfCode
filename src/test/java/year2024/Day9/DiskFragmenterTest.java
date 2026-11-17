package year2024.Day9;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class DiskFragmenterTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2024, 9, true);
    var result = DiskFragmenter.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(1928, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2024, 9, true);
    var result = DiskFragmenter.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(1, result);
  }
}
