package grader;

public abstract class Question {
    protected final String prompt;
    protected final String answer;
    protected final int points;

    public Question(String prompt, String answer, int points) {
        this.prompt = prompt;
        this.answer = answer;
        this.points = points;
    }

    public int points() {
        return points;
    }

    public abstract int score(String response);
}
