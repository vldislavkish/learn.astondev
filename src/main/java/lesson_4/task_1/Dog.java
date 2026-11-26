package lesson_4.task_1;

class Dog extends Animal {

    private static int countDog = 0;
    private final int dogSwimDistance = 10;
    private final int dogRunDistance = 500;

    Dog(String name) {
        super(name);
        countDog++;
    }

    @Override
    public void swim(int swimDistance) {
        if (dogSwimDistance >= swimDistance) {
            super.swim(swimDistance);
        } else {
            System.out.printf("Собака не может проплыть %d м.%n", swimDistance);
        }
    }

    @Override
    public void run(int runDistance) {
        if (dogRunDistance >= runDistance) {
            super.run(runDistance);
        } else {
            System.out.printf("Собака не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountDog() {
        System.out.printf("Количество собак: %d.%n", countDog);
    }
}