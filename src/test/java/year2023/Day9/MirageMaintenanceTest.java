package year2023.Day9;

import static year2023.Day9.MirageMaintenance.readHistoryInput;

import java.io.FileNotFoundException;
import java.util.List;
import org.junit.jupiter.api.Test;

public class MirageMaintenanceTest {

  @Test
  public void testExtrapolation() throws FileNotFoundException {
    List<SensorReading> readings = readHistoryInput("./src/test/java/year2023/Day9/input");
    Long sum =
        readings.stream()
            .mapToLong(
                x -> {
                  x.extrapolate();
                  return x.predictNextValue();
                })
            .reduce(Long::sum)
            .orElseThrow();
    assert sum == 114;
  }

  @Test
  public void testExtrapolationBackwards() throws FileNotFoundException {
    List<SensorReading> readings = readHistoryInput("./src/test/java/year2023/Day9/input");
    Long sum =
        readings.stream()
            .mapToLong(
                x -> {
                  x.extrapolate();
                  return x.predictBackwards();
                })
            .reduce(Long::sum)
            .orElseThrow();
    assert sum == 2;
  }
}
