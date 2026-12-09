package unit2;

public class Exercise02 {

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n 不能是负数: " + n);
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
