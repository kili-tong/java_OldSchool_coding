package unit5;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Exercise03 {

    public List<Integer> uniqueSorted(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers 不能是 null");
        }
        Set<Integer> sorted = new TreeSet<>();
        for (int number : numbers) {
            sorted.add(number);
        }
        return new ArrayList<>(sorted);
    }
}
