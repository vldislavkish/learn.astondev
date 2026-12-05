package lesson_4.task_2;

import java.awt.*;

public abstract class Shape implements ShapeMetrics {
    private final Color fillColor;
    private final Color borderColor;

    protected Shape(Color fillColor, Color borderColor) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public Color getFillColor() {
        return fillColor;
    }
}
