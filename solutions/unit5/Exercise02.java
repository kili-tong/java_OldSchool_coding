package unit5;

import java.util.HashMap;
import java.util.Map;

public class Exercise02 {

    public Map<String, Integer> wordCount(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text 不能是 null");
        }
        Map<String, Integer> counts = new HashMap<>();
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return counts;
        }
        for (String word : trimmed.split("\\s+")) {
            counts.merge(word.toLowerCase(), 1, Integer::sum);
        }
        return counts;
    }
}
