package unit2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Exercise04Test {

    private final Exercise04 exercise = new Exercise04();

    @Test
    void fizzBuzz_for_5() {
        assertEquals("1,2,Fizz,4,Buzz", exercise.fizzBuzz(5));
    }

    @Test
    void fizzBuzz_for_15() {
        assertEquals("1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz",
                exercise.fizzBuzz(15));
    }

    @Test
    void fizzBuzz_for_1_has_no_comma() {
        assertEquals("1", exercise.fizzBuzz(1));
    }

    @Test
    void fizzBuzz_for_3() {
        assertEquals("1,2,Fizz", exercise.fizzBuzz(3));
    }

    @Test
    void fizzBuzz_for_zero_or_negative_is_empty() {
        assertEquals("", exercise.fizzBuzz(0));
        assertEquals("", exercise.fizzBuzz(-5));
    }

    @Test
    void fizzBuzz_for_30_ends_with_FizzBuzz() {
        assertTrue(exercise.fizzBuzz(30).endsWith("FizzBuzz"));
    }
}
