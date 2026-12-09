package unit2;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Exercise03Test {

    private final Exercise03 exercise = new Exercise03();

    @Test
    void isPrime_true_for_2_the_smallest_prime() {
        assertTrue(exercise.isPrime(2));
    }

    @Test
    void isPrime_true_for_17() {
        assertTrue(exercise.isPrime(17));
    }

    @Test
    void isPrime_true_for_97() {
        assertTrue(exercise.isPrime(97));
    }

    @Test
    void isPrime_false_for_1() {
        assertFalse(exercise.isPrime(1));
    }

    @Test
    void isPrime_false_for_0_and_negative() {
        assertFalse(exercise.isPrime(0));
        assertFalse(exercise.isPrime(-7));
    }

    @Test
    void isPrime_false_for_composite_numbers() {
        assertFalse(exercise.isPrime(9));
        assertFalse(exercise.isPrime(49));
    }
}
