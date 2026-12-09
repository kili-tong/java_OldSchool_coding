package unit4;

/**
 * Unit 4 · 第 4 题：计数器（static 关键字）
 *
 * <p>题目：每个 Counter 对象记录自己被加了多少次，同时所有 Counter 对象
 * 合计被加了多少次。
 *
 * <p>要求：实现 increment()，让 count 加 1，同时让 sharedTotal 也加 1。
 *
 * <p>考察点：
 * <ul>
 *   <li>实例字段（不加 static）：每个对象一份，互不干扰</li>
 *   <li>静态字段（加 static）：整个类只有一份，所有对象共享</li>
 *   <li>静态方法只能访问静态字段，所以 getTotal() 必须是 static 的</li>
 * </ul>
 *
 * <p>自测时想一下：new 出两个对象，分别 increment 三次和两次，
 * 两个对象的 count 各是多少？共享的 total 又是多少？
 *
 * <p>提示：getCount / getTotal / reset 已经给你了，只需要补 increment。
 * 看懂 static 在这几个方法上的差别，本题就算过关。
 */
public class Exercise04 {

    private int count;
    private static int sharedTotal;

    public void increment() {
        // TODO: count 加 1，sharedTotal 也加 1
        throw new UnsupportedOperationException("TODO: 实现 increment 方法");
    }

    public int getCount() {
        return count;
    }

    /** 静态方法：整个类的总数，和具体某个对象无关。 */
    public static int getTotal() {
        return sharedTotal;
    }

    /** 静态方法：把总数清零。每个测试用例执行前都会调用它。 */
    public static void reset() {
        sharedTotal = 0;
    }
}
