package unit5;

import java.util.List;

/**
 * Unit 5 · 第 3 题：去重并排序
 *
 * <p>题目：实现 uniqueSorted，把数组里的数字去重后按从小到大放进一个 List 返回。传入 null 时抛 IllegalArgumentException。
 *
 * <p>例：[3, 1, 2, 3, 1] 得到 [1, 2, 3]
 *
 * <p>考察点：
 * <ul>
 *   <li>Set 的特性：自动去重；TreeSet 还会自动排序</li>
 *   <li>List 和 Set 之间怎么转换：new ArrayList&lt;&gt;(set)</li>
 *   <li>想清楚用哪个集合，代码就能少写一半</li>
 * </ul>
 *
 * <p>思路一：用 TreeSet 收一遍，再装进 ArrayList。思路二：用 Stream 的 distinct().sorted()。两种都写写看。
 */
public class Exercise03 {

    public List<Integer> uniqueSorted(int[] numbers) {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 uniqueSorted 方法");
    }
}
