package lesson_4.task_2;

import java.awt.*;

public class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width, Color fillColor, Color borderColor) {
        super(fillColor, borderColor);
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return calcPerimeter(length, width, length, width);
    }
}
