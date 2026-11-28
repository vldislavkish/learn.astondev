package lesson_4.task_2;

import java.awt.*;

public class Rectangle extends Shape {
    private final double sideA;
    private final double sideB;

    Rectangle(double sideA, double sideB, Color fillColor, Color borderColor) {
        super(fillColor, borderColor);
        this.sideA = sideA;
        this.sideB = sideB;
    }

    @Override
    public double getArea() {
        return sideA * sideB;
    }

    @Override
    public double getPerimeter() {
        return calcPerimeter(sideA, sideB, sideA, sideB);
    }
}
