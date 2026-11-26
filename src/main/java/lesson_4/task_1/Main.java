package lesson_4.task_1;

public class Main {
    public static void main(String[] args) {
        Bowl bowl = new Bowl();
        bowl.setBowlLevel(40);
        Cat[] cats = new Cat[]{new Cat("borya"), new Cat("jora"), new Cat("markiz")};

        for (Cat cat : cats) {
            cat.catEating(bowl, -15);
            cat.isSatiety();
            System.out.println(bowl.getBowlLevel());
        }
    }
}
