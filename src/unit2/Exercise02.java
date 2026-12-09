package unit2;

/**
 * Unit 2 · 第 2 题：阶乘
 *
 * <p>题目：实现 factorial，返回 n! = 1 × 2 × 3 × ... × n。
 * 规定 0! = 1。如果 n 是负数，抛出 IllegalArgumentException。
 *
 * <p>考察点：
 * <ul>
 *   <li>循环做累乘（初始值必须是 1，不能是 0）</li>
 *   <li>参数校验：非法输入要抛异常，而不是返回一个奇怪的数</li>
 *   <li>为什么返回类型是 long：13! 已经超过 int 的范围（int 最大约 21 亿）</li>
 * </ul>
 *
 * <p>抛异常的写法：{@code throw new IllegalArgumentException("n 不能是负数");}
 */
public class Exercise02 {

    public long factorial(int n) {
        throw new UnsupportedOperationException("TODO: 实现 factorial");
    }
}
