package unit1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Exercise01Test {

    private final Exercise01 exercise = new Exercise01();

    @Test
    void add_returns_sum() {
        assertEquals(5, exercise.add(2, 3));
    }

    @Test
    void add_works_with_negative_numbers() {
        assertEquals(-5, exercise.add(-2, -3));
    }

    @Test
    void add_with_zero() {
        assertEquals(3, exercise.add(0, 3));
        assertEquals(3, exercise.add(3, 0));
    }
}
