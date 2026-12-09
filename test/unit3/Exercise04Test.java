package unit3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Exercise04Test {

    private final Exercise04 exercise = new Exercise04();

    @Test
    void countVowels_counts_lowercase_vowels() {
        assertEquals(2, exercise.countVowels("hello"));
    }

    @Test
    void countVowels_counts_uppercase_vowels() {
        assertEquals(5, exercise.countVowels("AEIOU"));
    }

    @Test
    void countVowels_of_empty_string_is_0() {
        assertEquals(0, exercise.countVowels(""));
    }

    @Test
    void countVowels_of_null_is_0() {
        assertEquals(0, exercise.countVowels(null));
    }

    @Test
    void countVowels_of_consonants_only_is_0() {
        assertEquals(0, exercise.countVowels("bbb"));
    }

    @Test
    void countVowels_mixes_case() {
        assertEquals(2, exercise.countVowels("Java"));
    }
}
