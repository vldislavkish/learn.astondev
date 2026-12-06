package lesson_6.task_1;

import java.util.List;
import java.util.Set;

public class Student {
    private String name;
    private int group;
    private int course;
    private List<Integer> grades;

    public Student(String name, int group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public static void expulsionStudent(Set<Student> students) {
        students.removeIf(student -> student.avgGradeStudent() < 3);
    }

    public static void promotionStudentCourse(Set<Student> students) {
        for (Student student : students) {
            if (student.avgGradeStudent() >= 3) {
                student.course ++;
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.course == course) {
                System.out.printf("%s ", student.name);
            }
        }
    }

    private double avgGradeStudent() {
        int sum = 0;
        if (grades == null || grades.isEmpty()) {
            System.out.println("У данного студента нет оценок");
            return 0;
        } else {
            for (int grade : grades) {
                sum += grade;
            }
            return (double) sum / grades.size();
        }
    }
}
