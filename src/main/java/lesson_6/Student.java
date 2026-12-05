package lesson_6;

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

    public void expulsionStudent(Set<Student> students) {
        students.removeIf(student -> student.avgGradeStudent() < 3);
    }

    private double avgGradeStudent() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }
}
