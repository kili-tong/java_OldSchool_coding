package unit3;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise03Test {

    private final Exercise03 exercise = new Exercise03();

    @Test
    void reversed_returns_elements_in_opposite_order() {
        assertArrayEquals(new int[] {3, 2, 1}, exercise.reversed(new int[] {1, 2, 3}));
    }

    @Test
    void reversed_of_empty_array_is_empty() {
        assertArrayEquals(new int[0], exercise.reversed(new int[0]));
    }

    @Test
    void reversed_of_single_element() {
        assertArrayEquals(new int[] {9}, exercise.reversed(new int[] {9}));
    }

    @Test
    void reversed_does_not_modify_the_original_array() {
        int[] original = {1, 2, 3};
        exercise.reversed(original);
        assertArrayEquals(new int[] {1, 2, 3}, original);
    }

    @Test
    void reversed_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.reversed(null));
    }
}
