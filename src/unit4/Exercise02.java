package unit4;

/**
 * Unit 4 · 第 2 题：矩形
 *
 * <p>题目：补全矩形的构造器、面积、周长、是否正方形，以及 toString。
 *
 * <p>要求：
 * <ul>
 *   <li>构造器：宽或高为 0、负数时抛 IllegalArgumentException</li>
 *   <li>area()：面积 = 宽 × 高</li>
 *   <li>perimeter()：周长 = (宽 + 高) × 2</li>
 *   <li>isSquare()：宽和高相等</li>
 *   <li>toString()：必须返回这种格式 {@code Rectangle(3.0x4.0)}，注意是 3.0 不是 3</li>
 * </ul>
 *
 * <p>考察点：
 * <ul>
 *   <li>一个类可以有多个方法，它们共享同一批字段</li>
 *   <li>double 参与字符串拼接会自动变成 3.0 这种形式</li>
 *   <li>@Override：告诉编译器"我在重写父类 Object 的方法"，写错了会立刻报错</li>
 * </ul>
 *
 * <p>补充：所有类都默认继承 Object，Object 自带 toString、equals、hashCode，
 * 你自己写的每个类都可以重写它们。
 */
public class Exercise02 {

    private final double width;
    private final double height;

    public Exercise02(double width, double height) {
        // TODO: 校验参数并给字段赋值
        throw new UnsupportedOperationException("TODO: 实现构造器");
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double area() {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 area 方法");
    }

    public double perimeter() {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 perimeter 方法");
    }

    public boolean isSquare() {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 isSquare 方法");
    }

    @Override
    public String toString() {
        // TODO: 返回 "Rectangle(" + width + "x" + height + ")"
        throw new UnsupportedOperationException("TODO: 实现 toString 方法");
    }
}
