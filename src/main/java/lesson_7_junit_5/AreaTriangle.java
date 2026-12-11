package lesson_7_junit_5;

public class AreaTriangle {

    public double calculate(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0 ||
                a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Такой фигуры не существует");
        } else {
            double p = (a + b + c) / 2.0;
            return Math.sqrt(p * (p - a) * (p - b) * (p - c));
        }
    }
}
