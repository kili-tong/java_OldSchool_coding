package unit1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Exercise02Test {

    private final Exercise02 exercise = new Exercise02();

    @Test
    void isEven_true_for_even_number() {
        assertTrue(exercise.isEven(4));
    }

    @Test
    void isEven_false_for_odd_number() {
        assertFalse(exercise.isEven(7));
    }

    @Test
    void isEven_true_for_zero() {
        assertTrue(exercise.isEven(0));
    }

    @Test
    void isEven_works_with_negative_numbers() {
        assertTrue(exercise.isEven(-8));
        assertFalse(exercise.isEven(-3));
    }
}
