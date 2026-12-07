package year2026.Day5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import utils.InputReader;

public class RhythmicFactory {
  public static void main(String[] args) {
    var input = InputReader.readLines(2026, 5);

    var part1 = solvePart1(input);
    System.out.println("Part 1: " + part1);

    var part2 = solvePart2(input);
    System.out.println("Part 2: " + part2);
  }

  static Object solvePart1(List<String> lines) {
    String line = lines.getFirst();
    String[] commands = parseLine(line);
    long result = 0;

    List<String[]> commandSelections = new ArrayList<>();
    commandSelections.add(new String[] {}); // Zero presses

    for (String first : commands) {
      commandSelections.add(new String[] {first});
      for (String second : commands) {
        commandSelections.add(new String[] {first, second});
        for (String third : commands) {
          commandSelections.add(new String[] {first, second, third});
        }
      }
    }

    Set<Long> results = new HashSet<>();
    for (String[] command : commandSelections) {
      result += executeButtons(command, results);
    }

    return result;
  }

  private static long executeButtons(String[] commands, Set<Long> results) {
    long result = 0;
    for (String c : commands) {
      result = executeButton(c, result);
    }

    if (results.contains(result)) {
      return 0;
    }

    results.add(result);
    return result;
  }

  private static String[] parseLine(String line) {
    var l = line.split(" ");
    var result = new String[l.length];

    for (int i = 0; i < l.length; i++) {
      result[i] = l[i].substring(1, l[i].length() - 1);
    }
    return result;
  }

  static Object solvePart2(List<String> lines) {
    String line = lines.getFirst();
    String[] commands = parseLine(line);

    return followAllSequences(commands);
  }

  private static long followAllSequences(String[] commands) {
    int steps = 0;
    long fullResult = 0;
    long intermediate = 0;
    Set<Long> intermediates = new HashSet<>();
    intermediates.add(0L);

    return followAllSequences(commands, fullResult, intermediates, intermediate);
  }

  private static long followAllSequences(String[] commands, long fullResult, Set<Long> intermediates, long currentIntermediate) {
    for (String c : commands) {
      long previousIntermediate = currentIntermediate;
      currentIntermediate = executeButton(c, currentIntermediate);
      if ((intermediates.contains(currentIntermediate) || currentIntermediate > 9999)) {
        // stop
        currentIntermediate = previousIntermediate;
      }
      else {
        intermediates.add(currentIntermediate);

        fullResult += currentIntermediate;
        fullResult = followAllSequences(
            commands,
            fullResult,
            intermediates,
            currentIntermediate
        );

        currentIntermediate = previousIntermediate;
      }
    }

    return fullResult;

  }

  private static long executeButton(String c, long result) {
    if (c.length() == 1) {
      String amount = Long.toString(result);
      amount += c.charAt(0);
      result = Long.parseLong(amount);
    } else if (c.length() == 2) {
      char operator = c.charAt(0);
      char value = c.charAt(1);
      switch (operator) {
        case '*':
          result *= Long.parseLong(String.valueOf(value));
          break;
        case '/':
          result /= Long.parseLong(String.valueOf(value));
          break;
        default:
          throw new IllegalArgumentException("Operator '" + operator + " is not allowed");
      }

    } else if (c.equals("oct")) {
      result = Long.parseLong(Long.toString(result, 8));
    } else if (c.equals("bksp")) {
      String amount = Long.toString(result);
      if (amount.length() == 1) {
        result = 0;
      } else {
        result = Long.parseLong(amount.substring(0, amount.length() - 1));
      }
    } else if (c.charAt(1) == '-' && c.charAt(2) == '>') {
      char toReplace = c.charAt(0);
      char replacement = c.charAt(3);
      String amount = Long.toString(result);
      StringBuilder newString = new StringBuilder();
      for (char n : amount.toCharArray()) {
        if (n == toReplace) {
          newString.append(replacement);
        } else {
          newString.append(n);
        }
      }
      result = Long.parseLong(newString.toString());
    } else {
      throw new IllegalStateException("Command '" + c + "' not allowed");
    }
    return result;
  }

}
