package grader;

import java.util.Arrays;

public class MultiSelectQuestion extends Question {
    public MultiSelectQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    public int score(String response) {
        if (response == null) {
            return 0;
        }
        String[] want = answer.split(",");
        String[] got = response.split(",");
        Arrays.sort(want);
        Arrays.sort(got);
        return Arrays.equals(want, got) ? points : 0;
    }
}
