package unit5;

public class Exercise04 {

    public int parsePositiveInt(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text 不能是 null");
        }
        int value;
        try {
            value = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("不是合法的整数: " + text, e);
        }
        if (value <= 0) {
            throw new IllegalArgumentException("必须是正整数，实际是: " + value);
        }
        return value;
    }
}
