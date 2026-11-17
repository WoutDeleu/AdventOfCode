package year2023.Day1;

import org.junit.jupiter.api.Test;

public class TrebuchetTest {
  @Test
  public void TranscodingBaseTest() {
    assert Trebuchet.extractDigits("1abc2", false) == 12;
    assert Trebuchet.extractDigits("pqr3stu8vwx", false) == 38;
    assert Trebuchet.extractDigits("a1b2c3d4e5f", false) == 15;
    assert Trebuchet.extractDigits("treb7uchet", false) == 77;
  }

  @Test
  public void TranscodingBaseTestNumbersAllowed() {
    assert Trebuchet.extractDigits("two1nine", true) == 29;
    assert Trebuchet.extractDigits("eightwothree", true) == 83;
    assert Trebuchet.extractDigits("abcone2threexyz", true) == 13;
    assert Trebuchet.extractDigits("xtwone3four", true) == 24;
    assert Trebuchet.extractDigits("4nineeightseven2", true) == 42;
    assert Trebuchet.extractDigits("zoneight234", true) == 14;
    assert Trebuchet.extractDigits("7pqrstsixteen", true) == 76;
  }

  @Test
  public void TranscodingMultiLineTest() {
    assert Trebuchet.multiLineExtract(
            "two1nine\n"
                + "eightwothree\n"
                + "abcone2threexyz\n"
                + "xtwone3four\n"
                + "4nineeightseven2\n"
                + "zoneight234\n"
                + "7pqrstsixteen",
            true)
        == 281;
  }
}
