package unit4;

public class Exercise04 {

    private int count;
    private static int sharedTotal;

    public void increment() {
        count++;
        sharedTotal++;
    }

    public int getCount() {
        return count;
    }

    public static int getTotal() {
        return sharedTotal;
    }

    public static void reset() {
        sharedTotal = 0;
    }
}
