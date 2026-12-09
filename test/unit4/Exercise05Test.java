package unit4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import unit4.Exercise05.Circle;
import unit4.Exercise05.Shape;
import unit4.Exercise05.Square;

class Exercise05Test {

    private static final double DELTA = 0.001;

    @Test
    void circle_area_of_radius_1_is_pi() {
        assertEquals(Math.PI, new Circle(1).area(), DELTA);
    }

    @Test
    void circle_area_of_radius_2_is_4_pi() {
        assertEquals(Math.PI * 4, new Circle(2).area(), DELTA);
    }

    @Test
    void square_area_is_side_times_side() {
        assertEquals(16.0, new Square(4).area(), DELTA);
    }

    @Test
    void describe_uses_the_subclass_name() {
        assertEquals("Circle 面积=78.54", new Circle(5).describe());
    }

    @Test
    void describe_always_shows_two_decimals() {
        assertEquals("Square 面积=4.00", new Square(2).describe());
    }

    @Test
    void totalArea_adds_up_different_shapes_through_one_type() {
        Shape[] shapes = {new Circle(1), new Square(2)};
        assertEquals(Math.PI + 4, Exercise05.totalArea(shapes), DELTA);
    }

    @Test
    void totalArea_of_empty_array_is_0() {
        assertEquals(0.0, Exercise05.totalArea(new Shape[0]), DELTA);
    }

    @Test
    void negative_size_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(-1));
        assertThrows(IllegalArgumentException.class, () -> new Square(-1));
    }
}
