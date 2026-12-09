package unit3;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Exercise05Test {

    private final Exercise05 exercise = new Exercise05();

    @Test
    void isPalindrome_true_for_simple_word() {
        assertTrue(exercise.isPalindrome("level"));
    }

    @Test
    void isPalindrome_true_for_the_classic_sentence() {
        assertTrue(exercise.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void isPalindrome_true_when_case_differs() {
        assertTrue(exercise.isPalindrome("Was it a car or a cat I saw?"));
    }

    @Test
    void isPalindrome_false_for_normal_word() {
        assertFalse(exercise.isPalindrome("hello"));
    }

    @Test
    void isPalindrome_true_for_empty_string() {
        assertTrue(exercise.isPalindrome(""));
    }

    @Test
    void isPalindrome_false_when_letters_differ() {
        assertFalse(exercise.isPalindrome("0P"));
    }

    @Test
    void isPalindrome_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.isPalindrome(null));
    }
}
