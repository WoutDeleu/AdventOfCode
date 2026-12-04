package year2026.Day3;

import static utils.GridUtils.inBounds;
import static utils.GridUtils.printGrid;

import utils.InputReader;
import java.util.List;

public class FoggyForest {
  static void main(String[] args) {
    var input = InputReader.readLines(2026, 3);
    boolean[][] map = convertInputToMap(input);

    var part1 = solvePart1(map);
    System.out.println("Part 1: " + part1);

    var part2 = solvePart2(map);
    System.out.println("Part 2: " + part2);
  }

  static int solvePart1(boolean[][] map) {
    int squareCounter = 0;

    for (int i = 0; i < map.length; i++) {
      for (int j = 0; j < map[0].length; j++) {
        if (!map[i][j]) {
          continue;
        }

        // tree found
        // looking for next one on the line
        for (int y = j + 1; y < map[0].length; y++) {
          if (!map[i][y]) {
            continue;
          }

          int length = y - j;

          if (inBounds(i + length, j + length, map.length, map[0].length)
              && map[i][j]
              && map[i][j + length]
              && map[i + length][j]
              && map[i + length][j + length]) {
            squareCounter++;
          }
        }
      }
    }

    return squareCounter;
  }

  static Object solvePart2(boolean[][] map) {
    int squareCounter = 0;

    for (int i = 0; i < map.length; i++) {
      for (int j = 0; j < map[0].length; j++) {
        if (!map[i][j]) {
          continue;
        }

        // tree found
        // looking for next one on the line
        for (int x = i; x < map.length; x++) {
          for (int y = j+1; y < map[0].length; y++) {
            if (!map[x][y]) {
              continue;
            }

            int[] vector = new int[] {x - i, y - j};

            int[] c1 = new int[]{i, j};
            int[] c2 = new int[]{x, y};
            int[] c3 = new int[] {i+vector[1], j-vector[0]};
            int[] c4 = new int[] {c3[0]+vector[0], c3[1]+vector[1]};

            if (!inBounds(c3[0], c3[1], map.length, map[0].length)
                || !inBounds(c4[0], c4[1], map.length, map[0].length)) {
              continue;
            }

            // debug logging
            // System.out.printf("1 (%d,%d): %b%n", c1[0], c1[1], map[c1[0]][c1[1]]);
            // System.out.printf(
            //     "2 (%d,%d): %b%n", c2[0], c2[1], map[c2[0]][c2[1]]);
            // System.out.printf(
            //     "3 (%d,%d): %b%n", c3[0], c3[1], map[c3[0]][c3[1]]);
            // System.out.printf(
            //     "4 (%d,%d): %b%n", c4[0], c4[1], map[c4[0]][c4[1]]);

            if (map[c3[0]][c3[1]] && map[c4[0]][c4[1]]) {
              squareCounter++;
            }
          }
        }
      }
    }

    return squareCounter;
  }

  public static boolean[][] convertInputToMap(List<String> input) {
    boolean[][] map = new boolean[input.size()][input.getFirst().length()];
    int i = 0, j = 0;
    for (String line : input) {
      for (char c : line.toCharArray()) {
        map[i][j] = c == '#';
        j++;
      }
      i++;
      j = 0;
    }

    return map;
  }
}
