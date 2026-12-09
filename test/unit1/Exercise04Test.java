package unit1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Exercise04Test {

    private final Exercise04 exercise = new Exercise04();

    /** 浮点数比较要带一个误差范围（delta），因为 double 不能表示精确的小数。 */
    private static final double DELTA = 0.001;

    @Test
    void boiling_point_is_100_celsius() {
        assertEquals(100.0, exercise.fahrenheitToCelsius(212), DELTA);
    }

    @Test
    void freezing_point_is_0_celsius() {
        assertEquals(0.0, exercise.fahrenheitToCelsius(32), DELTA);
    }

    @Test
    void body_temperature_is_37_celsius() {
        assertEquals(37.0, exercise.fahrenheitToCelsius(98.6), DELTA);
    }

    @Test
    void minus_40_is_the_same_in_both_scales() {
        assertEquals(-40.0, exercise.fahrenheitToCelsius(-40), DELTA);
    }

    @Test
    void result_keeps_two_decimals() {
        assertEquals(37.78, exercise.fahrenheitToCelsius(100), DELTA);
    }
}
