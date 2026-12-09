package unit4;

import java.util.ArrayList;
import java.util.List;

public class Exercise03 {

    private final String name;
    private final List<Integer> scores = new ArrayList<>();

    public Exercise03(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("分数必须在 0 到 100 之间: " + score);
        }
        scores.add(score);
    }

    public double average() {
        if (scores.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.size();
    }

    public int highest() {
        if (scores.isEmpty()) {
            return 0;
        }
        int max = scores.get(0);
        for (int score : scores) {
            if (score > max) {
                max = score;
            }
        }
        return max;
    }

    public int scoreCount() {
        return scores.size();
    }
}
