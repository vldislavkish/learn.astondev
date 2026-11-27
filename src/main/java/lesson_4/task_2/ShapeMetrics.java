package lesson_4.task_2;

interface ShapeMetrics {

    default double getPerimeter(double... numbers) {
        double total = 0;
        for (double num : numbers) {
            total += num;
        }
        return total;
    }

    double getArea();
}