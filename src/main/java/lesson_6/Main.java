package lesson_6;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        Student s1 = new Student("Анна", 1, 1, List.of(5, 4, 5));
        Student s2 = new Student("Максим", 2, 1, List.of(2, 3, 2));

        students.add(s1);
        students.add(s2);
    }
}
