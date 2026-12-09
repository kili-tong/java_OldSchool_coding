package unit4;

public class Exercise05 {

    public abstract static class Shape {

        public abstract double area();

        public String describe() {
            return getClass().getSimpleName() + " 面积=" + String.format("%.2f", area());
        }
    }

    public static class Circle extends Shape {

        private final double radius;

        public Circle(double radius) {
            if (radius < 0) {
                throw new IllegalArgumentException("半径不能是负数: " + radius);
            }
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    public static class Square extends Shape {

        private final double side;

        public Square(double side) {
            if (side < 0) {
                throw new IllegalArgumentException("边长不能是负数: " + side);
            }
            this.side = side;
        }

        @Override
        public double area() {
            return side * side;
        }
    }

    public static double totalArea(Shape[] shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.area();
        }
        return total;
    }
}
