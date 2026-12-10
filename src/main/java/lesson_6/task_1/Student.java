package lesson_6.task_1;

import java.util.List;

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

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public double avgGradeStudent() {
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
