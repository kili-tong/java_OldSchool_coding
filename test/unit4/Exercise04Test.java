package unit4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Exercise04Test {

    /** 静态字段是全局状态，每个测试开始前先清干净，否则用例之间会互相影响。 */
    @BeforeEach
    void resetSharedTotal() {
        Exercise04.reset();
    }

    @Test
    void new_counter_starts_at_zero() {
        assertEquals(0, new Exercise04().getCount());
    }

    @Test
    void increment_adds_one_to_this_instance() {
        Exercise04 counter = new Exercise04();
        counter.increment();
        assertEquals(1, counter.getCount());
    }

    @Test
    void each_instance_keeps_its_own_count() {
        Exercise04 first = new Exercise04();
        Exercise04 second = new Exercise04();
        first.increment();
        first.increment();
        first.increment();
        second.increment();
        second.increment();
        assertEquals(3, first.getCount());
        assertEquals(2, second.getCount());
    }

    @Test
    void total_is_shared_by_all_instances() {
        Exercise04 first = new Exercise04();
        Exercise04 second = new Exercise04();
        first.increment();
        second.increment();
        second.increment();
        assertEquals(3, Exercise04.getTotal());
    }
}
