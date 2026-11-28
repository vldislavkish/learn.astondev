package lesson_4.task_2;

import java.awt.*;

public class Main {

    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangle(10, 15, Color.black, Color.blue),
                new Triangle(10, 15, 20, Color.BLACK, Color.GREEN),
                new Circle(11, Color.DARK_GRAY, Color.CYAN)
        };

        for (Shape shape : shapes) {
            System.out.printf("Фигура %s имеет периметр %.2f, площадь %.2f, цвет фона %s, цвет границ %s.%n",
                    shape.getClass().getSimpleName(),
                    shape.getPerimeter(),
                    shape.getArea(),
                    shape.getFillColor(),
                    shape.getBorderColor()
                    );
        }
    }
}
