package unit2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Exercise01Test {

    private final Exercise01 exercise = new Exercise01();

    @Test
    void sumToN_of_5_is_15() {
        assertEquals(15, exercise.sumToN(5));
    }

    @Test
    void sumToN_of_1_is_1() {
        assertEquals(1, exercise.sumToN(1));
    }

    @Test
    void sumToN_of_0_is_0() {
        assertEquals(0, exercise.sumToN(0));
    }

    @Test
    void sumToN_of_negative_is_0() {
        assertEquals(0, exercise.sumToN(-3));
    }

    @Test
    void sumToN_of_100_is_5050() {
        assertEquals(5050, exercise.sumToN(100));
    }
}
