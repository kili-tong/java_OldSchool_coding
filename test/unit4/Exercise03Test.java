package unit4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Exercise03Test {

    private static final double DELTA = 0.001;

    @Test
    void average_of_three_scores() {
        Exercise03 student = new Exercise03("李四");
        student.addScore(80);
        student.addScore(90);
        student.addScore(100);
        assertEquals(90.0, student.average(), DELTA);
    }

    @Test
    void average_keeps_the_decimal_part() {
        Exercise03 student = new Exercise03("李四");
        student.addScore(80);
        student.addScore(81);
        assertEquals(80.5, student.average(), DELTA);
    }

    @Test
    void average_of_no_scores_is_0() {
        assertEquals(0.0, new Exercise03("李四").average(), DELTA);
    }

    @Test
    void highest_returns_the_biggest_score() {
        Exercise03 student = new Exercise03("李四");
        student.addScore(59);
        student.addScore(95);
        student.addScore(72);
        assertEquals(95, student.highest());
    }

    @Test
    void highest_of_no_scores_is_0() {
        assertEquals(0, new Exercise03("李四").highest());
    }

    @Test
    void scoreCount_tracks_how_many_scores_were_added() {
        Exercise03 student = new Exercise03("李四");
        assertEquals(0, student.scoreCount());
        student.addScore(10);
        student.addScore(20);
        assertEquals(2, student.scoreCount());
    }

    @Test
    void score_out_of_range_throws() {
        Exercise03 student = new Exercise03("李四");
        assertThrows(IllegalArgumentException.class, () -> student.addScore(-1));
        assertThrows(IllegalArgumentException.class, () -> student.addScore(101));
    }

    @Test
    void boundary_scores_are_allowed() {
        Exercise03 student = new Exercise03("李四");
        student.addScore(0);
        student.addScore(100);
        assertEquals(2, student.scoreCount());
    }
}
