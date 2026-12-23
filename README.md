# Quiz / Exam Grader (COSC6048001 - Case 5)

![CI](https://github.com/kumay112/CoderePPT/actions/workflows/ci.yml/badge.svg)

Refactored Quiz / Exam Grader project for **COSC6048001 - Code Reengineering (Final Project Showcase)**.

- **Baseline commit (`main`):** `8b85a3f` (original legacy code at `9b12d47`)
- **Characterization tests commit:** `4085e25`
- **Refactored + new feature commit:** `5d13544`
- **New feature (Step 04 — Option c):** `NumericQuestion` (numeric answers with configurable tolerance), built with TDD without modifying `Grader.java`.

## Prerequisites
- Java 17 (JDK 17)
- On Windows PowerShell (if default `java` on `PATH` is older):
  ```powershell
  $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
  $env:Path = "$env:JAVA_HOME\bin;$env:Path"
  ```

## Build, Test & Coverage
```bash
# Linux / macOS
./mvnw clean test

# Windows PowerShell
.\mvnw.cmd clean test
```

JaCoCo coverage report is generated at `target/site/jacoco/index.html` (and XML at `target/site/jacoco/jacoco.xml`).

## Run Demo
```bash
# Linux / macOS
./mvnw compile && java -cp target/classes grader.Grader

# Windows PowerShell
.\mvnw.cmd compile && java -cp target/classes grader.Grader
```

Expected output (unchanged from legacy baseline):
```text
Ana: 50/50 (100.0%) -> A
Budi: 5/50 (10.0%) -> F
```

## Refactoring & Feature History (`refactor/quiz-grader`)

| Pattern / Refactoring | Commit | Where in Code | Category |
|---|---|---|---|
| Characterization Tests | `4085e25` | `GraderCharacterizationTest.java` | Safety Net |
| Replace Magic Number with Symbolic Constant | `911e893` | `Grader.java` (`GRADE_A_MIN`, `GRADE_B_MIN`, `GRADE_C_MIN`) | Simplifying Expressions |
| Extract Method | `5ca046b` | `Grader.java` (`toLetterGrade`) | Composing Methods |
| Encapsulate Fields & Clean Imports | `d2939f4` | `Question`, `Submission`, `Grader` | Encapsulation |
| Replace Type Code & Conditional with Polymorphism | `a5b72fa` | `abstract class Question` + 4 subclasses | Polymorphism |
| Extract Top-Level Classes (1 class per file) | `2ff8efa` | `Question.java`, `MultipleChoiceQuestion.java`, `TrueFalseQuestion.java`, `ShortAnswerQuestion.java`, `MultiSelectQuestion.java`, `Submission.java`, `Grader.java` | Modularity |
| New Question Type via TDD (Option c) | `5d13544` | `NumericQuestion.java` + `NumericQuestionTest.java` | Open/Closed Extension |

## Before vs After Metrics (Measured by JaCoCo 0.8.12)

| Metric (Scope) | Before (`8b85a3f` / `4085e25`) | After (`5d13544`) | Delta |
|---|---|---|---|
| Cyclomatic Complexity (`Grader.score()`) | 11 | 3 | ↓ 73% |
| Cyclomatic Complexity (`Grader.report()`) | 5 | 2 | ↓ 60% |
| Cyclomatic Complexity (`Grader` class total) | 21 | 14 | ↓ 33% |
| Lines (`Grader.score()` JaCoCo lines) | 12 lines | 6 lines | ↓ 50% |
| Lines (`Grader.report()` JaCoCo lines) | 7 lines | 5 lines | ↓ 29% |
| Coupling (`Grader.score()`) | Coupled to 4 string type codes + `Arrays` | Delegates polymorphically to `Question` only | Isolated from concrete subtypes |
| Line Coverage (project total) | 0% (`8b85a3f`) | 90.6% (77/85 lines) | ↑ 90.6 pts |
| Branch Coverage (project total) | 0% (`8b85a3f`) | 100.0% (42/42 branches) | ↑ 100 pts |
| `NumericQuestion` Coverage (New Feature) | N/A | 100% line (16/16), 100% branch (12/12) | Full TDD coverage |
