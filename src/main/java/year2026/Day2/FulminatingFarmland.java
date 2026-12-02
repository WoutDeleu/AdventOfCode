package year2026.Day2;

import java.util.ArrayList;
import java.util.List;
import utils.InputReader;

public class FulminatingFarmland {
  static void main(String[] args) {
    String input = InputReader.readLines(2026, 2).getFirst();

    var part1 = solvePart1(input);
    System.out.println("Part 1: " + part1);

    var part2 = solvePart2(input);
    System.out.println("Part 2: " + part2);
  }

  static Object solvePart1(String program) {
    char[] instructions = program.toCharArray();
    char[] pattern = "roygbv".toCharArray();

    return calculateTotalDistanceTraveled(instructions, pattern);
  }

  static Object solvePart2(String program) {
    char[] instructions = program.toCharArray();
    char[] pattern = "roygbv".toCharArray();

    List<Character> sortedInstructions = new ArrayList<>();
    char c = pattern[0];

    while (instructions.length > sortedInstructions.size()) {
      int occurrences = countOccurrences(instructions, c);
      for (int i = 0; i < occurrences; i++) {
        sortedInstructions.add(c);
      }

      c = getFurtestCharacter(pattern, c);
    }

    return calculateTotalDistanceTraveled(toCharArray(sortedInstructions), pattern);
  }

  private static char[] toCharArray(List<Character> list) {
    char[] array = new char[list.size()];
    for (int i = 0; i < list.size(); i++) {
      array[i] = list.get(i);
    }
    return array;
  }

  private static char getFurtestCharacter(char[] pattern, char c) {
    int i = findPosition(pattern, c);
    if (i == 0) {
      return pattern[pattern.length - 1];
    }
    return pattern[i - 1];
  }

  private static int countOccurrences(char[] instructions, char c) {
    int count = 0;
    for (char instruction : instructions) {
      if (instruction == c) {
        count++;
      }
    }
    return count;
  }

  private static int calculateTotalDistanceTraveled(char[] instructions, char[] pattern) {
    int currentPosition = 0;
    int distanceTraveled = 0;
    for (char c : instructions) {
      int previousPosition = currentPosition;
      currentPosition = findPosition(pattern, c);
      distanceTraveled +=
          calculateDistanceTraveledBetween(pattern, previousPosition, currentPosition);
    }
    return distanceTraveled;
  }

  private static int calculateDistanceTraveledBetween(
      char[] pattern, int previousPosition, int currentPosition) {
    if (currentPosition <= previousPosition) {
      return pattern.length - (previousPosition - currentPosition);
    }
    return currentPosition - previousPosition;
  }

  private static int findPosition(char[] pattern, char c) {
    for (int i = 0; i < pattern.length; i++) {
      if (pattern[i] == c) {
        return i;
      }
    }
    throw new RuntimeException("");
  }
}
