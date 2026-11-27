package lesson_4.task_2;

interface ShapeMetrics {

    default double calcPerimeter(double... numbers) {
        double total = 0;
        for (double num : numbers) {
            total += num;
        }
        return total;
    }

    double getArea();

    double getPerimeter();
}