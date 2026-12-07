# Module 2: Grade Analyzer

Run the analyzer from this folder so it can find `scores.txt`:

```powershell
cd module2
javac GradeAnalyzer.java
java GradeAnalyzer
```

Put one integer score from 0 to 100 on each line of `scores.txt`. Blank lines are
ignored; malformed and out-of-range values are reported and skipped. The
analysis is printed to the terminal and written to `report.txt`, which is
ignored by Git.