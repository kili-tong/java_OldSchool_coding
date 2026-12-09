package unit3;

/**
 * Unit 3 · 第 1 题：数组求和
 *
 * <p>题目：实现 sumOf，返回数组里所有元素的和。空数组返回 0；
 * 数组为 null 时抛出 IllegalArgumentException。
 *
 * <p>考察点：
 * <ul>
 *   <li>数组的声明与遍历：{@code int[]}、length 属性（注意没有括号）</li>
 *   <li>增强 for 循环（for-each）：不需要下标时更简洁</li>
 *   <li>null 与"空"的区别：null 是"根本没有数组"，空数组是"长度为 0 的数组"</li>
 * </ul>
 *
 * <p>对比一下两种写法，都写一遍：
 * <pre>
 * for (int i = 0; i &lt; numbers.length; i++) { ... numbers[i] ... }
 * for (int number : numbers) { ... number ... }
 * </pre>
 */
public class Exercise01 {

    public int sumOf(int[] numbers) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 sumOf 方法");
    }
}
