package lesson_4.task_1;

class Cat extends Animal {

    private static int countCat = 0;
    private final int catRunDistance = 200;
    private boolean satiety = false;

    Cat(String name) {
        super(name);
        countCat++;
    }

    @Override
    public void swim(int swimDistance) {
        System.out.println("Кот не умеет плавать");
    }

    @Override
    public void run(int runDistance) {
        if (catRunDistance >= runDistance) {
            super.run(runDistance);
        } else {
            System.out.printf("Кот не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountCat() {
        System.out.printf("Количество котов: %d.%n", countCat);
    }

    public void catEating(Bowl bowl, int catEat) {
        if (catEat > 0) {
            if (bowl.getBowlLevel() >= catEat) {
                int bowlLevel = bowl.getBowlLevel() - catEat;
                bowl.setBowlLevel(bowlLevel);
                satiety = true;
            } else {
                System.out.printf("Для котика %s недостаточно еды в миске%n", name);
            }
        } else {
            System.out.println("Недопустимое кол-во еды");
        }
    }

    public void isSatiety() {
        if (satiety) {
            System.out.printf("Котик %s сыт.%n", name);
        } else {
            System.out.printf("Котик %s не сыт.%n", name);
        }
    }
}