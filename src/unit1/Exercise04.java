package unit1;

/**
 * Unit 1 · 第 4 题：华氏度转摄氏度
 *
 * <p>题目：把华氏温度换算成摄氏温度，结果保留两位小数。
 *
 * <p>换算公式：摄氏 = (华氏 - 32) × 5 ÷ 9
 *
 * <p>考察点：
 * <ul>
 *   <li>double 浮点类型与整数字面量的区别（5 和 5.0 不是一回事）</li>
 *   <li>整数除法会截断小数，想保留小数必须有 double 参与运算</li>
 *   <li>Math.round() 配合乘除实现"保留两位小数"</li>
 * </ul>
 *
 * <p>保留两位小数的套路：{@code Math.round(值 * 100) / 100.0}。
 * 试试把 100.0 写成 100 会发生什么，然后想清楚为什么。
 */
public class Exercise04 {

    public double fahrenheitToCelsius(double fahrenheit) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 fahrenheitToCelsius 方法");
    }
}
