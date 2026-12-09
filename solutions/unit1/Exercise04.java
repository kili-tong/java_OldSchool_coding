package unit1;

public class Exercise04 {

    public double fahrenheitToCelsius(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5 / 9.0;
        return Math.round(celsius * 100) / 100.0;
    }
}
