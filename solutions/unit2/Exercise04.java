package unit2;

public class Exercise04 {

    public String fizzBuzz(int n) {
        if (n <= 0) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) {
                builder.append(',');
            }
            if (i % 15 == 0) {
                builder.append("FizzBuzz");
            } else if (i % 3 == 0) {
                builder.append("Fizz");
            } else if (i % 5 == 0) {
                builder.append("Buzz");
            } else {
                builder.append(i);
            }
        }
        return builder.toString();
    }
}
