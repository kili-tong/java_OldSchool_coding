package unit4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Exercise02Test {

    private static final double DELTA = 0.001;

    @Test
    void area_is_width_times_height() {
        assertEquals(12.0, new Exercise02(3, 4).area(), DELTA);
    }

    @Test
    void perimeter_is_width_plus_height_times_two() {
        assertEquals(14.0, new Exercise02(3, 4).perimeter(), DELTA);
    }

    @Test
    void isSquare_true_when_sides_are_equal() {
        assertTrue(new Exercise02(5, 5).isSquare());
    }

    @Test
    void isSquare_false_for_a_rectangle() {
        assertFalse(new Exercise02(3, 4).isSquare());
    }

    @Test
    void toString_uses_the_expected_format() {
        assertEquals("Rectangle(3.0x4.0)", new Exercise02(3, 4).toString());
    }

    @Test
    void zero_or_negative_sides_throw() {
        assertThrows(IllegalArgumentException.class, () -> new Exercise02(0, 4));
        assertThrows(IllegalArgumentException.class, () -> new Exercise02(3, -1));
    }
}
