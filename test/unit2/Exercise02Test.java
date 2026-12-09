package unit2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise02Test {

    private final Exercise02 exercise = new Exercise02();

    @Test
    void factorial_of_5_is_120() {
        assertEquals(120L, exercise.factorial(5));
    }

    @Test
    void factorial_of_0_is_1() {
        assertEquals(1L, exercise.factorial(0));
    }

    @Test
    void factorial_of_1_is_1() {
        assertEquals(1L, exercise.factorial(1));
    }

    @Test
    void factorial_of_20_fits_in_long_but_would_overflow_int() {
        assertEquals(2432902008176640000L, exercise.factorial(20));
    }

    @Test
    void factorial_of_negative_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.factorial(-1));
    }
}
