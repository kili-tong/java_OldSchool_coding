package unit1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Exercise03Test {

    private final Exercise03 exercise = new Exercise03();

    @Test
    void maxOfThree_returns_largest() {
        assertEquals(3, exercise.maxOfThree(1, 2, 3));
    }

    @Test
    void maxOfThree_works_when_largest_is_first() {
        assertEquals(3, exercise.maxOfThree(3, 2, 1));
    }

    @Test
    void maxOfThree_works_when_largest_is_second() {
        assertEquals(3, exercise.maxOfThree(1, 3, 2));
    }

    @Test
    void maxOfThree_works_with_negative_numbers() {
        assertEquals(-1, exercise.maxOfThree(-5, -1, -3));
    }

    @Test
    void maxOfThree_works_when_all_equal() {
        assertEquals(7, exercise.maxOfThree(7, 7, 7));
    }
}
