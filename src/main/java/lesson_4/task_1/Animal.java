package lesson_4.task_1;


class Program {
    public static void main(String[] args) {
//        Animal qwe = new Animal("qwe");
//        qwe.run(123);
//        qwe.swim(123);
//        Animal.getCountAnimal();

        Dog dogAsd = new Dog("asd");
        Dog dogZxc = new Dog("zxc");
//        dogAsd.run(15);
//        dogZxc.swim(5);
        Dog.getCountDog();
        Animal.getCountAnimal();
        Cat catAsd = new Cat("asd");
        catAsd.swim(123);
        catAsd.run(250);
        Animal.getCountAnimal();
        Cat.getCountCat();

    }
}


public class Animal {
    private final String name;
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

    Dog(String name){
        super(name);
        countDog++;
    }

    @Override
    public void swim(int swimDistance) {
        int dogSwimDistance = 10;
        if (dogSwimDistance >= swimDistance){
            System.out.print("Собака по имени ");
            super.swim(swimDistance);
        } else {
            System.out.printf("Собака не может проплыть %d м.%n", swimDistance);
        }
    }

    @Override
    public void run(int runDistance) {
        int dogRunDistance = 500;
        if (dogRunDistance >= runDistance){
            System.out.print("Собака по имени ");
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
        int catRunDistance = 200;
        if (catRunDistance >= runDistance){
            System.out.print("Кот по имени ");
            super.run(runDistance);
        } else {
            System.out.printf("Кот не может пробежать %d м.%n", runDistance);
        }
    }

    public static void getCountCat(){
        System.out.printf("Количество котов: %d.%n", countCat);
    }
}