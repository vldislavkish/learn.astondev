package lesson_4.task_1;

public class Main {
    public static void main(String[] args) {
        Bowl bowl = new Bowl();
        bowl.addFood(40);
        Cat[] cats = new Cat[]{new Cat("borya"), new Cat("jora"), new Cat("markiz")};

        for (Cat cat : cats) {
            cat.catEat(bowl, 15);
            cat.showSatiety();
            System.out.println(bowl.getBowlLevel());
        }
    }
}
