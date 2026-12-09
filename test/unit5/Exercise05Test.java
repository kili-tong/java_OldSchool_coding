package unit5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import unit5.Exercise05.Pair;

class Exercise05Test {

    @Test
    void getFirst_and_getSecond_return_the_stored_values() {
        Pair<Integer, String> pair = new Pair<>(1, "two");
        assertEquals(1, pair.getFirst().intValue());
        assertEquals("two", pair.getSecond());
    }

    @Test
    void swap_exchanges_the_two_values() {
        Pair<Integer, String> pair = new Pair<>(1, "two");
        Pair<String, Integer> swapped = pair.swap();
        assertEquals("two", swapped.getFirst());
        assertEquals(1, swapped.getSecond().intValue());
    }

    @Test
    void swap_returns_a_new_object_and_keeps_the_original_untouched() {
        Pair<Integer, String> pair = new Pair<>(1, "two");
        Pair<String, Integer> swapped = pair.swap();
        assertNotSame(pair, swapped);
        assertEquals(1, pair.getFirst().intValue());
        assertEquals("two", pair.getSecond());
    }

    @Test
    void pairs_with_the_same_values_are_equal() {
        assertEquals(new Pair<>(1, "two"), new Pair<>(1, "two"));
    }

    @Test
    void pairs_with_different_values_are_not_equal() {
        assertFalse(new Pair<>(1, "two").equals(new Pair<>(2, "two")));
        assertFalse(new Pair<>(1, "two").equals(new Pair<>(1, "three")));
    }

    @Test
    void pair_is_not_equal_to_other_types_or_null() {
        assertFalse(new Pair<>(1, "two").equals("not a pair"));
        assertFalse(new Pair<>(1, "two").equals(null));
    }

    @Test
    void equal_pairs_have_the_same_hashCode() {
        assertEquals(new Pair<>(1, "two").hashCode(), new Pair<>(1, "two").hashCode());
    }

    @Test
    void toString_uses_parentheses_and_a_comma() {
        assertEquals("(1, two)", new Pair<>(1, "two").toString());
    }

    @Test
    void a_pair_can_hold_two_different_types() {
        Pair<String, Double> pair = new Pair<>("价格", 9.9);
        assertEquals("价格", pair.getFirst());
        assertEquals(9.9, pair.getSecond().doubleValue(), 0.001);
    }

    @Test
    void equals_with_null_first_value_is_fine() {
        // Pair 里的值本身可以是 null，比较时要用 Objects.equals 才不会空指针
        assertTrue(new Pair<>(null, "b").equals(new Pair<>(null, "b")));
    }

}
