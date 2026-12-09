package unit2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Exercise05Test {

    private final Exercise05 exercise = new Exercise05();

    @Test
    void reverseNumber_of_123_is_321() {
        assertEquals(321, exercise.reverseNumber(123));
    }

    @Test
    void reverseNumber_keeps_the_minus_sign() {
        assertEquals(-654, exercise.reverseNumber(-456));
    }

    @Test
    void reverseNumber_drops_trailing_zeros() {
        assertEquals(21, exercise.reverseNumber(120));
    }

    @Test
    void reverseNumber_of_0_is_0() {
        assertEquals(0, exercise.reverseNumber(0));
    }

    @Test
    void reverseNumber_of_single_digit_is_itself() {
        assertEquals(7, exercise.reverseNumber(7));
    }
}
