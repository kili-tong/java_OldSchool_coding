package unit5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class Exercise01Test {

    private final Exercise01 exercise = new Exercise01();

    @Test
    void evenNumbers_keeps_only_even_numbers() {
        assertEquals(List.of(2, 4, 6),
                exercise.evenNumbers(List.of(1, 2, 3, 4, 5, 6)));
    }

    @Test
    void evenNumbers_keeps_the_original_order() {
        assertEquals(List.of(8, 2, 4),
                exercise.evenNumbers(List.of(8, 7, 2, 9, 4)));
    }

    @Test
    void evenNumbers_of_empty_list_is_empty() {
        assertEquals(List.of(), exercise.evenNumbers(List.of()));
    }

    @Test
    void evenNumbers_works_with_negative_numbers() {
        assertEquals(List.of(-4),
                exercise.evenNumbers(List.of(-4, -3, 5)));
    }

    @Test
    void evenNumbers_does_not_modify_the_input_list() {
        List<Integer> input = new ArrayList<>(List.of(1, 2, 3, 4));
        exercise.evenNumbers(input);
        assertEquals(List.of(1, 2, 3, 4), input);
    }

    @Test
    void evenNumbers_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.evenNumbers(null));
    }
}
