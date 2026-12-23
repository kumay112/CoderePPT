package grader;

public class ShortAnswerQuestion extends Question {
    public ShortAnswerQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    public int score(String response) {
        if (response == null) {
            return 0;
        }
        return response.trim().equalsIgnoreCase(answer.trim()) ? points : 0;
    }
}
