package unit5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise04Test {

    private final Exercise04 exercise = new Exercise04();

    @Test
    void parsePositiveInt_parses_a_plain_number() {
        assertEquals(42, exercise.parsePositiveInt("42"));
    }

    @Test
    void parsePositiveInt_ignores_surrounding_whitespace() {
        assertEquals(7, exercise.parsePositiveInt(" 7 "));
    }

    @Test
    void parsePositiveInt_accepts_one() {
        assertEquals(1, exercise.parsePositiveInt("1"));
    }

    @Test
    void parsePositiveInt_rejects_zero() {
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt("0"));
    }

    @Test
    void parsePositiveInt_rejects_negative_numbers() {
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt("-1"));
    }

    @Test
    void parsePositiveInt_rejects_non_numbers() {
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt("abc"));
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt("12.5"));
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt(""));
    }

    @Test
    void parsePositiveInt_rejects_numbers_too_big_for_int() {
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt("99999999999"));
    }

    @Test
    void parsePositiveInt_rejects_null() {
        assertThrows(IllegalArgumentException.class, () -> exercise.parsePositiveInt(null));
    }
}
