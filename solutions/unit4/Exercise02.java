package unit4;

public class Exercise02 {

    private final double width;
    private final double height;

    public Exercise02(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("宽和高都必须大于 0");
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return (width + height) * 2;
    }

    public boolean isSquare() {
        return width == height;
    }

    @Override
    public String toString() {
        return "Rectangle(" + width + "x" + height + ")";
    }
}
