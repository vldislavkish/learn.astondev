package lesson_4.task_1;

public class Animal {
    protected final String name;
    private static int countAnimal = 0;

    public Animal(String name) {
        this.name = name;
        countAnimal++;
    }

    public void swim(int swimDistance) {
        if (swimDistance > 0) {
            System.out.printf("%s проплыл %d м.%n", name, swimDistance);
        } else {
            System.out.printf("Животное не может проплыть %d м.%n", swimDistance);
        }
    }

    public void run(int runDistance) {
        if (runDistance > 0) {
            System.out.printf("%s пробежал %d м.%n", name, runDistance);
        } else {
            System.out.printf("Животное не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountAnimal() {
        System.out.printf("Количество животных: %d.%n", countAnimal);
    }
}
