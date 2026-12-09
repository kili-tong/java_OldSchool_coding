package unit3;

public class Exercise01 {

    public int sumOf(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers 不能是 null");
        }
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}
