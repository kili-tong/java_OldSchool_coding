package unit3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise02Test {

    private final Exercise02 exercise = new Exercise02();

    @Test
    void maxOf_returns_largest_element() {
        assertEquals(9, exercise.maxOf(new int[] {3, 9, 2}));
    }

    @Test
    void maxOf_works_with_all_negative_numbers() {
        assertEquals(-1, exercise.maxOf(new int[] {-5, -1, -8}));
    }

    @Test
    void maxOf_single_element() {
        assertEquals(7, exercise.maxOf(new int[] {7}));
    }

    @Test
    void maxOf_works_when_max_is_the_first_element() {
        assertEquals(100, exercise.maxOf(new int[] {100, 1, 2}));
    }

    @Test
    void maxOf_empty_array_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.maxOf(new int[0]));
    }

    @Test
    void maxOf_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.maxOf(null));
    }
}
