package unit3;

/**
 * Unit 3 · 第 3 题：反转数组
 *
 * <p>题目：实现 reversed，返回一个内容和 numbers 相反的新数组。
 * 要求不能修改传进来的原数组。数组为 null 时抛出 IllegalArgumentException。
 * 例：[1, 2, 3] 得到 [3, 2, 1]。
 *
 * <p>考察点：
 * <ul>
 *   <li>用 new 创建数组：{@code new int[numbers.length]}</li>
 *   <li>下标映射：新数组的第 i 个 = 原数组的第 length - 1 - i 个</li>
 *   <li>数组是引用类型：直接 return numbers 会把原数组也改掉（测试会检查这一点）</li>
 * </ul>
 */
public class Exercise03 {

    public int[] reversed(int[] numbers) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 reversed 方法");
    }
}
