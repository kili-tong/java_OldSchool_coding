package unit5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class Exercise02Test {

    private final Exercise02 exercise = new Exercise02();

    @Test
    void wordCount_counts_how_often_each_word_appears() {
        assertEquals(Map.of("the", 2, "cat", 1),
                exercise.wordCount("the cat the"));
    }

    @Test
    void wordCount_is_case_insensitive() {
        assertEquals(Map.of("hello", 3),
                exercise.wordCount("Hello hello HELLO"));
    }

    @Test
    void wordCount_handles_extra_and_leading_spaces() {
        assertEquals(Map.of("a", 1, "b", 1),
                exercise.wordCount("   a    b   "));
    }

    @Test
    void wordCount_handles_newlines_and_tabs() {
        assertEquals(Map.of("x", 2, "y", 1),
                exercise.wordCount("x\ty\nx"));
    }

    @Test
    void wordCount_of_single_word() {
        assertEquals(Map.of("java", 1), exercise.wordCount("java"));
    }

    @Test
    void wordCount_of_empty_string_is_empty_map() {
        assertEquals(Map.of(), exercise.wordCount(""));
    }

    @Test
    void wordCount_of_blank_string_is_empty_map() {
        assertEquals(Map.of(), exercise.wordCount("     "));
    }

    @Test
    void wordCount_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> exercise.wordCount(null));
    }
}
