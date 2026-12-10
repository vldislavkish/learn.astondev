package lesson_6.task_1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student anna = new Student("Анна", 101, 1, List.of(5, 4, 5));
        Student maxim = new Student("Максим", 101, 1, List.of(2, 3, 2));
        Student oleg = new Student("Олег", 102, 2, List.of(3, 3, 4));
        Student elena = new Student("Елена", 102, 1, List.of());

        StudentCollection collection = new StudentCollection();
        collection.addStudent(anna);
        collection.addStudent(maxim);
        collection.addStudent(oleg);
        collection.addStudent(elena);

        collection.expulsionStudent();

        collection.promotionStudentCourse();

        collection.printStudents(2);

        collection.printStudents(3);
    }
}