package year2026.Day5;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
import utils.InputReader;

public class RhythmicFactoryTest {
  @Test
  public void testPart1() {
    var input = InputReader.readLines(2026, 5, true);
    var result = RhythmicFactory.solvePart1(input);

    System.out.println("Part 1 result: " + result);
    assertEquals(4268L, result);
  }

  @Test
  public void testPart2() {
    var input = InputReader.readLines(2026, 5, true);
    var result = RhythmicFactory.solvePart2(input);

    System.out.println("Part 2 result: " + result);
    assertEquals(35332647L, result);
  }
}
