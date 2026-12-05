package year2026.Day4;

import java.util.Arrays;
import java.util.List;
import utils.InputReader;

public class PerilousPier {
  public static void main(String[] args) {
    var input = InputReader.readLines(2026, 4);

    var part1 = solvePart1(input);
    System.out.println("Part 1: " + part1);

    var part2 = solvePart2(input);
    System.out.println("Part 2: " + part2);
  }

  static Object solvePart1(List<String> barcodes) {
    int amountOfInstructions = 0;

    for (String line : barcodes) {
      amountOfInstructions += findShortestCycle(line);
    }

    return amountOfInstructions;
  }

  private static int findShortestCycle(String barcode) {
    for (int cycleLength = 1; cycleLength <= barcode.length(); cycleLength++) {
      Character[] instructions = new Character[cycleLength];
      Arrays.fill(instructions, null);
      boolean isValidCycle = true;

      for (int position = 0; position < barcode.length(); position++) {
        char color = barcode.charAt(position);
        if (color == '?') {
          continue;
        }

        int cyclePosition = position % cycleLength;
        Character instruction = instructions[cyclePosition];

        if (instruction == null) {
          instructions[cyclePosition] = color;
        } else if (instruction != color) {
          isValidCycle = false;
          break;
        }
      }

      if (isValidCycle) {
        return cycleLength;
      }
    }

    return barcode.length();
  }

  static Object solvePart2(List<String> barcodes) {
    int amountOfInstructions = 0;

    StringBuilder sb = new StringBuilder();
    for (String line : barcodes) {
      sb.append(line);
    }

    return findShortestCycle(sb.toString());
  }
}
