package unit4;

/**
 * Unit 4 · 第 1 题：银行账户
 *
 * <p>本单元开始写"真正的类"了：字段 + 构造器 + 方法。
 *
 * <p>题目：补全构造器和存取款方法。
 * <ul>
 *   <li>构造器：owner 为 null 或空白字符串时抛 IllegalArgumentException；
 *       initialBalance 小于 0 时抛 IllegalArgumentException</li>
 *   <li>deposit：金额小于等于 0 时抛 IllegalArgumentException，否则加到余额上</li>
 *   <li>withdraw：金额小于等于 0 时抛 IllegalArgumentException；
 *       金额大于余额时抛 IllegalStateException</li>
 * </ul>
 *
 * <p>考察点：
 * <ul>
 *   <li>构造器：给字段赋初值，方法名和类名一样，没有返回值类型</li>
 *   <li>封装：字段是 private 的，外界只能通过方法改余额</li>
 *   <li>两种异常的区别：参数非法用 IllegalArgumentException，
 *       对象当前状态不允许这次调用用 IllegalStateException</li>
 *   <li>String 判空：{@code owner == null || owner.isBlank()}</li>
 * </ul>
 */
public class Exercise01 {

    private final String owner;
    private double balance;

    public Exercise01(String owner, double initialBalance) {
        // TODO: 校验参数并给字段赋值
        throw new UnsupportedOperationException("TODO: 实现构造器");
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        // TODO: 先校验金额，再累加余额
        throw new UnsupportedOperationException("TODO: 实现 deposit 方法");
    }

    public void withdraw(double amount) {
        // TODO: 先校验金额，再检查余额够不够
        throw new UnsupportedOperationException("TODO: 实现 withdraw 方法");
    }
}
