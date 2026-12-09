package unit5;

import java.util.ArrayList;
import java.util.List;

/**
 * Unit 5 · 第 1 题：挑出偶数
 *
 * <p>题目：实现 evenNumbers，返回一个新列表，里面只保留原列表中的偶数，顺序保持不变。传入 null 时抛 IllegalArgumentException。
 *
 * <p>考察点：
 * <ul>
 *   <li>集合与数组的区别：List 用 size() 和 get(i)，长度还可以变</li>
 *   <li>泛型 List&lt;Integer&gt;：规定了列表里装的是 Integer 对象</li>
 *   <li>自动装箱：往 List&lt;Integer&gt; 里 add(5) 会自动变成 Integer</li>
 *   <li>不要修改传进来的列表，而是新建一个返回（和 Unit 3 反转数组一个道理）</li>
 * </ul>
 *
 * <p>先用普通的 for-each 写一遍。写完之后再想想用 Stream 怎么写：numbers.stream().filter(n -&gt; n % 2 == 0).toList()
 */
public class Exercise01 {

    public List<Integer> evenNumbers(List<Integer> numbers) {
        // TODO: 新建一个 ArrayList，遍历 numbers，把偶数 add 进去
        throw new UnsupportedOperationException("TODO: 实现 evenNumbers 方法");
    }
}
