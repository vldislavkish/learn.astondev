package lesson_6.task_1;


import java.util.HashSet;
import java.util.Set;


public class StudentCollection {
    private Set<Student> students;

    public StudentCollection() {
        this(new HashSet<>());
    }

    public StudentCollection(Set<Student> students) {
        this.students = (students == null) ? new HashSet<>() : new HashSet<>(students);
    }

    public void expulsionStudent() {
        students.removeIf(student -> student.avgGradeStudent() < 3);
    }

    public void promotionStudentCourse() {
        for (Student student : students) {
            if (student.avgGradeStudent() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public void printStudents(int course) {
        System.out.printf("Студенты %d курса: ", course);
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.printf("%s ", student.getName());
            }
        }
        System.out.println();
    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }
}