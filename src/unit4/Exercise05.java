package unit4;

/**
 * Unit 4 · 第 5 题：形状与多态
 *
 * <p>题目：Shape 是抽象父类，describe() 已经写好了。
 * 请补全 Circle 和 Square 的构造器、area() 方法，以及算总面积的方法。
 *
 * <p>要求：
 * <ul>
 *   <li>Circle 的面积 = π × 半径的平方，用 Math.PI（测试允许 0.001 的误差）</li>
 *   <li>Square 的面积 = 边长 × 边长</li>
 *   <li>半径或边长为负时抛 IllegalArgumentException</li>
 *   <li>totalArea：把数组里所有形状的面积加起来，空数组返回 0</li>
 * </ul>
 *
 * <p>考察点：
 * <ul>
 *   <li>继承：子类用 extends 继承父类，getClass().getSimpleName() 会返回子类的名字</li>
 *   <li>抽象方法：父类只声明"有这个方法"，具体怎么算由子类实现</li>
 *   <li>多态：totalArea 的参数类型是 Shape[]，里面装的可以是 Circle 也可以是 Square，
 *       调用 area() 时自动执行对应子类的实现——这就是多态最实用的地方</li>
 *   <li>@Override：实现抽象方法时也应该加上它</li>
 * </ul>
 */
public class Exercise05 {

    /** 形状的抽象父类：所有形状都有面积，但怎么算由子类决定。 */
    public abstract static class Shape {

        public abstract double area();

        /** 已经给你了：用子类名字 + 两位小数的面积拼一句话。 */
        public String describe() {
            return getClass().getSimpleName() + " 面积=" + String.format("%.2f", area());
        }
    }

    public static class Circle extends Shape {

        private final double radius;

        public Circle(double radius) {
            // TODO: 校验半径并赋值
            throw new UnsupportedOperationException("TODO: 实现 Circle 的构造器");
        }

        @Override
        public double area() {
            // TODO: 实现
            throw new UnsupportedOperationException("TODO: 实现 Circle.area 方法");
        }
    }

    public static class Square extends Shape {

        private final double side;

        public Square(double side) {
            // TODO: 校验边长并赋值
            throw new UnsupportedOperationException("TODO: 实现 Square 的构造器");
        }

        @Override
        public double area() {
            // TODO: 实现
            throw new UnsupportedOperationException("TODO: 实现 Square.area 方法");
        }
    }

    public static double totalArea(Shape[] shapes) {
        // TODO: 遍历数组，把每个形状的面积加起来
        throw new UnsupportedOperationException("TODO: 实现 totalArea 方法");
    }
}
