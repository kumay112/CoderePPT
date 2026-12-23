package grader;

public class MultipleChoiceQuestion extends Question {
    public MultipleChoiceQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    public int score(String response) {
        if (response == null) {
            return 0;
        }
        return response.equalsIgnoreCase(answer) ? points : 0;
    }
}
