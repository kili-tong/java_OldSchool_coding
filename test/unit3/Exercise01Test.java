package unit3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise01Test {

    private final Exercise01 exercise = new Exercise01();

    @Test
    void sumOf_adds_all_elements() {
        assertEquals(6, exercise.sumOf(new int[] {1, 2, 3}));
    }

    @Test
    void sumOf_empty_array_is_0() {
        assertEquals(0, exercise.sumOf(new int[0]));
    }

    @Test
    void sumOf_single_element() {
        assertEquals(5, exercise.sumOf(new int[] {5}));
    }

    @Test
    void sumOf_works_with_negative_numbers() {
        assertEquals(0, exercise.sumOf(new int[] {-1, 1}));
        assertEquals(-6, exercise.sumOf(new int[] {-1, -2, -3}));
    }

    @Test
    void sumOf_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.sumOf(null));
    }
}
