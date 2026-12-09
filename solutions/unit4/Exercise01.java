package unit4;

public class Exercise01 {

    private final String owner;
    private double balance;

    public Exercise01(String owner, double initialBalance) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("owner 不能为空");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("初始余额不能是负数: " + initialBalance);
        }
        this.owner = owner;
        this.balance = initialBalance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("存款金额必须大于 0: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("取款金额必须大于 0: " + amount);
        }
        if (amount > balance) {
            throw new IllegalStateException("余额不足，当前余额: " + balance);
        }
        balance -= amount;
    }
}
