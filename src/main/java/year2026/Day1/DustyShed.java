package year2026.Day1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import utils.InputReader;

public class DustyShed {
  public static void main(String[] args) {
    var input = InputReader.readLines(2026, 1);
    int[] ids = input.stream().mapToInt(Integer::parseInt).toArray();

    var part1 = solvePart1(ids);
    System.out.println("Part 1: " + part1);

    var part2 = solvePart2(ids);
    System.out.println("Part 2: " + part2);
  }

  static long solvePart1(int[] ids) {
    var sortedEntries = sortListBasedOnOccurrence(ids);

    int v1 = sortedEntries.get(0).getKey();
    int v2 = sortedEntries.get(1).getKey();
    int v3 = sortedEntries.get(2).getKey();

    return (long) v1 * v2 * v3;
  }

  static long solvePart2(int[] ids) {
    var sortedEntries = sortListBasedOnOccurrence(ids);

    int v1 = sortedEntries.get(sortedEntries.size() - 1).getKey();
    int v2 = sortedEntries.get(sortedEntries.size() - 2).getKey();
    int v3 = sortedEntries.get(sortedEntries.size() - 3).getKey();

    return (long) v1 * v2 * v3;
  }

  private static List<Entry<Integer, Integer>> sortListBasedOnOccurrence(int[] ids) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int id : ids) {
      map.put(id, map.getOrDefault(id, 0) + 1);
    }

    List<Entry<Integer, Integer>> sortedEntries = new ArrayList<>(map.entrySet());
    sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
    return sortedEntries;
  }
}
