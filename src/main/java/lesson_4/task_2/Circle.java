package lesson_4.task_2;

import java.awt.*;

public class Circle extends Shape {
    private final double radius;

    Circle(double radius, Color fillColor, Color borderColor) {
        super(fillColor, borderColor);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
