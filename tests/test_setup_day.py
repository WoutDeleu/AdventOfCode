import os
from pathlib import Path
import shutil
import subprocess
import tempfile
import unittest


ROOT = Path(__file__).resolve().parents[1]


class SetupDayTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        self.work = Path(self.temp.name)
        shutil.copytree(ROOT / "templates", self.work / "templates")

    def run_setup(self, *args, input="", env=None):
        return subprocess.run(
            ["bash", str(ROOT / "setup-day.sh"), *args],
            cwd=self.work, input=input, text=True, capture_output=True, env=env,
        )

    def test_manual_title_names_classes_and_preserves_existing_files(self):
        result = self.run_setup("2025", "3", input="Mull It Over\n")
        self.assertEqual(result.returncode, 0, result.stderr + result.stdout)
        solution = self.work / "src/main/java/year2025/Day3/MullItOver.java"
        test = self.work / "src/test/java/year2025/Day3/MullItOverTest.java"
        self.assertIn("class MullItOver", solution.read_text())
        self.assertIn("class MullItOverTest", test.read_text())
        self.assertIn("MullItOver.solvePart1", test.read_text())
        self.assertIn("-Dtest=year2025.Day3.MullItOverTest", result.stdout)
        self.assertIn('exec.mainClass="year2025.Day3.MullItOver"', result.stdout)
        solution.write_text("existing solution\n")
        result = self.run_setup("2025", "3", input="Mull It Over\n")
        self.assertEqual(result.returncode, 0, result.stderr + result.stdout)
        self.assertEqual(solution.read_text(), "existing solution\n")

    def test_fetched_title_names_classes_without_prompt(self):
        bin_dir = self.work / "bin"
        bin_dir.mkdir()
        curl = bin_dir / "curl"
        curl.write_text("""#!/bin/bash
while [ "$#" -gt 0 ]; do
  if [ "$1" = "-o" ]; then output=$2; shift 2; else url=$1; shift; fi
done
if [[ "$url" == */input ]]; then
  echo 'puzzle input' > "$output"
else
  echo '<article><h2>--- Day 2: Red-Nosed Reports ---</h2></article>' > "$output"
fi
printf 200
""")
        curl.chmod(0o755)
        env = os.environ.copy()
        env["AOC_SESSION"] = "test-session"
        env["PATH"] = str(bin_dir) + os.pathsep + env["PATH"]
        result = self.run_setup("2024", "2", "--fetch", env=env)
        self.assertEqual(result.returncode, 0, result.stderr + result.stdout)
        self.assertTrue((self.work / "src/main/java/year2024/Day2/RedNosedReports.java").exists())
        self.assertTrue((self.work / "src/test/java/year2024/Day2/RedNosedReportsTest.java").exists())

    def test_saved_story_supplies_title_without_prompt(self):
        challenge = self.work / "Challenges/2024/Day10"
        challenge.mkdir(parents=True)
        (challenge / "README.md").write_text("## --- Day 10: Hoof It ---\n")
        result = self.run_setup("2024", "10")
        self.assertEqual(result.returncode, 0, result.stderr + result.stdout)
        self.assertTrue((self.work / "src/main/java/year2024/Day10/HoofIt.java").exists())

    def test_missing_title_fails_without_generating_java(self):
        result = self.run_setup("2025", "3")
        self.assertNotEqual(result.returncode, 0)
        self.assertFalse(list(self.work.glob("src/**/*.java")))

    def test_title_punctuation_and_invalid_name(self):
        result = self.run_setup("2023", "1", input="Trebuchet?!\n")
        self.assertEqual(result.returncode, 0, result.stderr + result.stdout)
        self.assertTrue((self.work / "src/main/java/year2023/Day1/Trebuchet.java").exists())
        result = self.run_setup("2023", "2", input="123 ?!\n")
        self.assertNotEqual(result.returncode, 0)
        self.assertFalse(list(self.work.glob("src/**/Day2/*.java")))


if __name__ == "__main__":
    unittest.main()
