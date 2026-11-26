package lesson_4.task_1;


class Program {
    public static void main(String[] args) {
//        Animal qwe = new Animal("qwe");
//        qwe.run(123);
//        qwe.swim(123);
//        Animal.getCountAnimal();

//        Dog dogAsd = new Dog("asd");
//        Dog dogZxc = new Dog("zxc");
//        Dog.getCountDog();
//        dogAsd.run(-15);
//        dogZxc.swim(5);
//        Dog.getCountDog();
//        Animal.getCountAnimal();
//        Cat catAsd = new Cat("asd");
//        catAsd.swim(123);
//        catAsd.run(250);
//        Animal.getCountAnimal();
//        Cat.getCountCat();

        Bowl bowl = new Bowl();
        bowl.setBowlLevel(40);
        Cat[] cats = new Cat[] {new Cat("borya"), new Cat("jora"), new Cat("markiz")};

        for (Cat cat: cats) {
            cat.catEating(bowl, -15);
            cat.isSatiety();
            System.out.println(bowl.getBowlLevel());
        }
    }
}


public class Animal {
    protected final String name;
    private static int countAnimal = 0;

    public Animal(String name){
        this.name = name;
        countAnimal++;
    }

    public void swim(int swimDistance){
        if (swimDistance > 0){
            System.out.printf("%s проплыл %d м.%n", name, swimDistance);
        } else {
            System.out.printf("Животное не может проплыть %d м.%n", swimDistance);
        }

    }

    public void run(int runDistance){
        if (runDistance > 0) {
            System.out.printf("%s пробежал %d м.%n", name, runDistance);
        } else {
            System.out.printf("Животное не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountAnimal(){
        System.out.printf("Количество животных: %d.%n", countAnimal);
    }
}


class Dog extends Animal {

    private static int countDog = 0;
    private final int dogSwimDistance = 10;
    private final int dogRunDistance = 500;

    Dog(String name){
        super(name);
        countDog++;
    }

    @Override
    public void swim(int swimDistance) {
        if (dogSwimDistance >= swimDistance){
            super.swim(swimDistance);
        } else {
            System.out.printf("Собака не может проплыть %d м.%n", swimDistance);
        }
    }

    @Override
    public void run(int runDistance) {
        if (dogRunDistance >= runDistance){
            super.run(runDistance);
        } else {
            System.out.printf("Собака не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountDog(){
        System.out.printf("Количество собак: %d.%n", countDog);
    }
}


class Cat extends Animal {

    private static int countCat = 0;
    private final int catRunDistance = 200;
    private boolean satiety = false;

    Cat(String name){
        super(name);
        countCat++;
    }

    @Override
    public void swim(int swimDistance) {
        System.out.println("Кот не умеет плавать");
    }

    @Override
    public void run(int runDistance) {
        if (catRunDistance >= runDistance){
            super.run(runDistance);
        } else {
            System.out.printf("Кот не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountCat(){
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


class Bowl {
    private int bowlLevel;

    public void setBowlLevel(int bowlLevel) {
        if (bowlLevel >= 0) {
            this.bowlLevel = bowlLevel;
        } else {
            System.out.printf("Наполняемость миски не может быть равна %d%n", bowlLevel);
        }
    }

    public int getBowlLevel() {
        return bowlLevel;
    }

    public void addFood(int foodLevel) {
        if (foodLevel > 0) {
            this.bowlLevel += foodLevel;
        } else {
            System.out.println("Недопустимое кол-во еды");
        }
    }
}