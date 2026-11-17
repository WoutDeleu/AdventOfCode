package year2023.Day3;

import static year2023.Day3.GearCollector.collectGears;
import static year2023.Day3.GearRatios.*;
import static year2023.Day3.PartsCollector.collectParts;

import java.io.FileNotFoundException;
import org.junit.jupiter.api.Test;

public class GearRatiosTest {
  @Test
  public void collectPartsTest() throws FileNotFoundException {
    char[][] schematic = readSchematic("./src/test/java/year2023/Day3/input");
    assert collectParts(schematic) == 4361;
  }

  @Test
  public void collectGearsTest() throws FileNotFoundException {
    char[][] schematic = readSchematic("./src/test/java/year2023/Day3/input");
    System.out.println(collectGears(schematic));
    assert collectGears(schematic) == 467835;
  }
}
