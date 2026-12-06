package lesson_6.task_1;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        Student anna = new Student("Анна", 101, 1, List.of(5, 4, 5));
        Student maxim = new Student("Максим", 101, 1, List.of(2, 3, 2));
        Student oleg = new Student("Олег", 102, 2, List.of(3, 3, 4));
        Student empty = new Student("Елена", 102, 1, List.of());

        students.add(anna);
        students.add(maxim);
        students.add(oleg);
        students.add(empty);

        Student.expulsionStudent(students);
        Student.promotionStudentCourse(students);

        System.out.print("Студенты 2 курса: ");
        Student.printStudents(students, 2);
        System.out.println();

        System.out.print("Студенты 3 курса: ");
        Student.printStudents(students, 3);
        System.out.println();
    }
}