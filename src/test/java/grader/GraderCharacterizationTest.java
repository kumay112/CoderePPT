package grader;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class GraderCharacterizationTest {

    private Grader sampleGrader() {
        Grader grader = new Grader();
        grader.add(new MultipleChoiceQuestion("2+2?", "4", 10));
        grader.add(new TrueFalseQuestion("Java is OO?", "true", 5));
        grader.add(new ShortAnswerQuestion("Capital of France?", "Paris", 15));
        grader.add(new MultiSelectQuestion("Even numbers?", "2,4,6", 20));
        return grader;
    }

    @Test
    void scoresMultipleChoiceCaseInsensitively() {
        Grader grader = new Grader();
        grader.add(new MultipleChoiceQuestion("Letter?", "B", 10));

        assertEquals(10, grader.score(new Submission("S1", List.of("B"))));
        assertEquals(10, grader.score(new Submission("S2", List.of("b"))));
        assertEquals(0, grader.score(new Submission("S3", List.of("C"))));
    }

    @Test
    void scoresTrueFalseCaseInsensitively() {
        Grader grader = new Grader();
        grader.add(new TrueFalseQuestion("Java is OO?", "true", 5));

        assertEquals(5, grader.score(new Submission("S1", List.of("true"))));
        assertEquals(5, grader.score(new Submission("S2", List.of("TRUE"))));
        assertEquals(0, grader.score(new Submission("S3", List.of("false"))));
    }

    @Test
    void scoresShortAnswerTrimmedAndCaseInsensitively() {
        Grader grader = new Grader();
        grader.add(new ShortAnswerQuestion("Capital of France?", "  Paris  ", 15));

        assertEquals(15, grader.score(new Submission("S1", List.of("Paris"))));
        assertEquals(15, grader.score(new Submission("S2", List.of("  paris  "))));
        assertEquals(0, grader.score(new Submission("S3", List.of("London"))));
    }

    @Test
    void scoresMultiSelectRegardlessOfOrderAndRequiresExactSet() {
        Grader grader = new Grader();
        grader.add(new MultiSelectQuestion("Even numbers?", "2,4,6", 20));

        assertEquals(20, grader.score(new Submission("SameOrder", List.of("2,4,6"))));
        assertEquals(20, grader.score(new Submission("DifferentOrder", List.of("6,2,4"))));
        assertEquals(0, grader.score(new Submission("Partial", List.of("2,4"))));
        assertEquals(0, grader.score(new Submission("Extra", List.of("2,4,6,8"))));
    }

    @Test
    void treatsMissingResponsesAsEmptyString() {
        Grader grader = sampleGrader();

        assertEquals(10, grader.score(new Submission("Short", List.of("4"))));
        assertEquals(0, grader.score(new Submission("Empty", Collections.emptyList())));
    }

    @Test
    void computesMaxScoreForPopulatedAndEmptyGrader() {
        assertEquals(50, sampleGrader().maxScore());
        assertEquals(0, new Grader().maxScore());
    }

    @Test
    void formatsReportsForLegacyMainSamples() {
        Grader grader = sampleGrader();

        assertEquals(
                "Ana: 50/50 (100.0%) -> A",
                grader.report(new Submission("Ana", Arrays.asList("4", "true", "paris", "6,2,4"))));
        assertEquals(
                "Budi: 5/50 (10.0%) -> F",
                grader.report(new Submission("Budi", Arrays.asList("3", "true", "London", "2,4"))));
    }

    @ParameterizedTest
    @CsvSource({
            "85, A",
            "84, B",
            "70, B",
            "69, C",
            "60, C",
            "59, F"
    })
    void assignsExpectedLetterGradeAtBoundaries(int earnedPoints, String expectedGrade) {
        Grader grader = new Grader();
        grader.add(new MultipleChoiceQuestion("Boundary?", "ok", earnedPoints));
        if (earnedPoints < 100) {
            grader.add(new MultipleChoiceQuestion("Rest?", "ok", 100 - earnedPoints));
        }

        String report = grader.report(new Submission("Stu", List.of("ok", "wrong")));
        assertEquals("Stu: " + earnedPoints + "/100 (" + (double) earnedPoints + "%) -> " + expectedGrade, report);
    }

    @Test
    void formatsEmptyGraderReportAsZeroPercentF() {
        Grader grader = new Grader();

        assertEquals("Nobody: 0/0 (0.0%) -> F", grader.report(new Submission("Nobody", Collections.emptyList())));
    }

    @Test
    void returnsZeroSafelyForNullResponses() {
        assertEquals(0, new MultipleChoiceQuestion("2+2?", "4", 10).score(null));
        assertEquals(0, new TrueFalseQuestion("OO?", "true", 5).score(null));
        assertEquals(0, new ShortAnswerQuestion("Capital?", "Paris", 15).score(null));
        assertEquals(0, new MultiSelectQuestion("Even?", "2,4,6", 20).score(null));
    }
}
