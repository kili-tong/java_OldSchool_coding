package unit2;

/**
 * Unit 2 · 第 3 题：质数判断
 *
 * <p>题目：实现 isPrime，n 是质数返回 true，否则返回 false。
 * 质数：大于 1，且只能被 1 和自身整除的数。所以 2 是质数；1、0、负数都不是。
 *
 * <p>考察点：
 * <ul>
 *   <li>循环 + 提前 return：一旦发现能整除就可以立刻给出答案</li>
 *   <li>循环结束后才 return，别漏了"全部检查完，一个因子都没找到"这种情况</li>
 *   <li>边界处理：小于 2 的数</li>
 * </ul>
 *
 * <p>进阶（可选）：检查因子只需要检查到 n 的平方根就够了，因为因子总是成对出现。
 * 把循环条件写成 i 乘以 i 小于等于 n，可以避免调用 Math.sqrt。
 */
public class Exercise03 {

    public boolean isPrime(int n) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 isPrime 方法");
    }
}
