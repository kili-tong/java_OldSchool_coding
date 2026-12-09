package unit3;

public class Exercise03 {

    public int[] reversed(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("numbers 不能是 null");
        }
        int[] result = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            result[i] = numbers[numbers.length - 1 - i];
        }
        return result;
    }
}
