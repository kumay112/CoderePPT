package grader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Grader {
    private static final double GRADE_A_MIN = 85.0;
    private static final double GRADE_B_MIN = 70.0;
    private static final double GRADE_C_MIN = 60.0;

    private final List<Question> questions = new ArrayList<>();

    public void add(Question q) {
        questions.add(q);
    }

    public int score(Submission sub) {
        int total = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            String resp = i < sub.responses.size() ? sub.responses.get(i) : "";
            total += q.score(resp);
        }
        return total;
    }

    public int maxScore() {
        int max = 0;
        for (Question q : questions) {
            max += q.points();
        }
        return max;
    }

    private String toLetterGrade(double pct) {
        if (pct >= GRADE_A_MIN) {
            return "A";
        } else if (pct >= GRADE_B_MIN) {
            return "B";
        } else if (pct >= GRADE_C_MIN) {
            return "C";
        }
        return "F";
    }

    public String report(Submission sub) {
        int s = score(sub);
        int max = maxScore();
        double pct = max == 0 ? 0 : (s * 100.0 / max);
        String grade = toLetterGrade(pct);
        return sub.student + ": " + s + "/" + max + " (" + pct + "%) -> " + grade;
    }

    public static void main(String[] args) {
        Grader g = new Grader();
        g.add(new MultipleChoiceQuestion("2+2?", "4", 10));
        g.add(new TrueFalseQuestion("Java is OO?", "true", 5));
        g.add(new ShortAnswerQuestion("Capital of France?", "Paris", 15));
        g.add(new MultiSelectQuestion("Even numbers?", "2,4,6", 20));

        System.out.println(g.report(new Submission("Ana", Arrays.asList("4", "true", "paris", "6,2,4"))));
        System.out.println(g.report(new Submission("Budi", Arrays.asList("3", "true", "London", "2,4"))));
    }
}
