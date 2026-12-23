package grader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NumericQuestionTest {

    @Test
    void awardsFullPointsForExactMatch() {
        NumericQuestion q = new NumericQuestion("Value of pi?", 3.14, 0.01, 10);

        assertEquals(10, q.score("3.14"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"3.15", "3.13", "3.145", "  3.14  "})
    void awardsFullPointsWithinToleranceOrWithWhitespace(String response) {
        NumericQuestion q = new NumericQuestion("Value of pi?", 3.14, 0.01, 10);

        assertEquals(10, q.score(response));
    }

    @ParameterizedTest
    @ValueSource(strings = {"3.16", "3.12", "3.0", "100"})
    void returnsZeroOutsideTolerance(String response) {
        NumericQuestion q = new NumericQuestion("Value of pi?", 3.14, 0.01, 10);

        assertEquals(0, q.score(response));
    }

    @Test
    void supportsNegativeValuesAndZeroTolerance() {
        NumericQuestion exactZeroTol = new NumericQuestion("Answer?", 42.0, 0.0, 5);
        assertEquals(5, exactZeroTol.score("42"));
        assertEquals(5, exactZeroTol.score("42.0"));
        assertEquals(0, exactZeroTol.score("42.0001"));

        NumericQuestion negativeExpected = new NumericQuestion("Temp?", -10.5, 0.5, 10);
        assertEquals(10, negativeExpected.score("-11.0"));
        assertEquals(10, negativeExpected.score("-10.0"));
        assertEquals(0, negativeExpected.score("-11.1"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "", "   ", "NaN", "Infinity", "-Infinity"})
    void returnsZeroForInvalidOrNonFiniteResponses(String response) {
        NumericQuestion q = new NumericQuestion("Value of pi?", 3.14, 0.01, 10);

        assertEquals(0, q.score(response));
    }

    @Test
    void returnsZeroForNullResponse() {
        NumericQuestion q = new NumericQuestion("Value of pi?", 3.14, 0.01, 10);

        assertEquals(0, q.score(null));
    }

    @Test
    void rejectsNegativeOrNonFiniteConstructorArguments() {
        assertThrows(IllegalArgumentException.class, () -> new NumericQuestion("Bad tol?", 1.0, -0.1, 10));
        assertThrows(IllegalArgumentException.class, () -> new NumericQuestion("NaN exp?", Double.NaN, 0.1, 10));
        assertThrows(IllegalArgumentException.class, () -> new NumericQuestion("Inf tol?", 1.0, Double.POSITIVE_INFINITY, 10));
    }

    @Test
    void integratesSeamlesslyWithGraderWithoutChangingGraderClass() {
        Grader grader = new Grader();
        grader.add(new MultipleChoiceQuestion("2+2?", "4", 10));
        grader.add(new TrueFalseQuestion("Java is OO?", "true", 10));
        grader.add(new ShortAnswerQuestion("Capital of France?", "Paris", 20));
        grader.add(new MultiSelectQuestion("Even numbers?", "2,4,6", 20));
        grader.add(new NumericQuestion("Value of pi?", 3.14, 0.01, 40));

        assertEquals(100, grader.maxScore());
        assertEquals(
                "Citra: 100/100 (100.0%) -> A",
                grader.report(new Submission("Citra", List.of("4", "true", "paris", "6,2,4", "3.145"))));
        assertEquals(
                "Doni: 60/100 (60.0%) -> C",
                grader.report(new Submission("Doni", List.of("4", "true", "paris", "6,2,4", "3.20"))));
    }
}
