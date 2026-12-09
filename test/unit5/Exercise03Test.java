package unit5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

class Exercise03Test {

    private final Exercise03 exercise = new Exercise03();

    @Test
    void uniqueSorted_removes_duplicates_and_sorts() {
        assertEquals(List.of(1, 2, 3),
                exercise.uniqueSorted(new int[] {3, 1, 2, 3, 1}));
    }

    @Test
    void uniqueSorted_of_empty_array_is_empty() {
        assertEquals(List.of(), exercise.uniqueSorted(new int[0]));
    }

    @Test
    void uniqueSorted_of_single_element() {
        assertEquals(List.of(7), exercise.uniqueSorted(new int[] {7}));
    }

    @Test
    void uniqueSorted_works_with_negative_numbers() {
        assertEquals(List.of(-5, 0, 3),
                exercise.uniqueSorted(new int[] {3, -5, 0, -5, 3}));
    }

    @Test
    void uniqueSorted_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.uniqueSorted(null));
    }
}
