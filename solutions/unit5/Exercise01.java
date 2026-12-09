package unit5;

import java.util.ArrayList;
import java.util.List;

public class Exercise01 {

    public List<Integer> evenNumbers(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers 不能是 null");
        }
        List<Integer> result = new ArrayList<>();
        for (int number : numbers) {
            if (number % 2 == 0) {
                result.add(number);
            }
        }
        return result;
    }
}
