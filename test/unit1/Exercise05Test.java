package unit1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Exercise05Test {

    private final Exercise05 exercise = new Exercise05();

    @Test
    void isLeapYear_true_for_2024() {
        assertTrue(exercise.isLeapYear(2024));
    }

    @Test
    void isLeapYear_false_for_2023() {
        assertFalse(exercise.isLeapYear(2023));
    }

    @Test
    void isLeapYear_true_for_2000_because_divisible_by_400() {
        assertTrue(exercise.isLeapYear(2000));
    }

    @Test
    void isLeapYear_false_for_1900_because_divisible_by_100() {
        assertFalse(exercise.isLeapYear(1900));
    }

    @Test
    void isLeapYear_true_for_2016() {
        assertTrue(exercise.isLeapYear(2016));
    }
}
