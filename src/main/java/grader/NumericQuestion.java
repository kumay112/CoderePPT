package grader;

public class NumericQuestion extends Question {
    private static final double EPSILON = 1e-9;

    private final double expected;
    private final double tolerance;

    public NumericQuestion(String prompt, double expected, double tolerance, int points) {
        super(prompt, Double.toString(expected), points);
        if (!Double.isFinite(expected)) {
            throw new IllegalArgumentException("Expected value must be finite");
        }
        if (!Double.isFinite(tolerance) || tolerance < 0.0) {
            throw new IllegalArgumentException("Tolerance must be a finite non-negative number");
        }
        this.expected = expected;
        this.tolerance = tolerance;
    }

    @Override
    public int score(String response) {
        if (response == null) {
            return 0;
        }
        try {
            double parsed = Double.parseDouble(response.trim());
            if (!Double.isFinite(parsed)) {
                return 0;
            }
            return Math.abs(parsed - expected) <= tolerance + EPSILON ? points : 0;
        } catch (NumberFormatException ex) {
            return 0;
        }
    }
}
