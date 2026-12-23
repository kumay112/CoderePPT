package grader;

import java.util.List;

public class Submission {
    final String student;
    final List<String> responses;

    public Submission(String student, List<String> responses) {
        this.student = student;
        this.responses = responses;
    }
}
