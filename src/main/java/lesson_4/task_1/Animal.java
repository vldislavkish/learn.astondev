package lesson_4.task_1;


class Program {
    public static void main(String[] args) {
//        Animal qwe = new Animal("qwe");
//        qwe.run(123);
//        qwe.swim(123);
//        Animal.getCountAnimal();

        Dog dogAsd = new Dog("asd");
        dogAsd.run(5020);
    }
}


public class Animal {
    private String name;
    static int countAnimal = 0;

    public Animal(String name){
        this.name = name;
        countAnimal++;
    }

    public void swim(int swimDistance){
        System.out.printf("%s проплыл %d м.%n", name, swimDistance);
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

    static int countDog = 0;
    private final int dogRunDistance = 500;
    private final int dogSwimDistance = 10;

    Dog(String name){
        super(name);
        countDog++;
    }

    @Override
    public void run(int runDistance) {

        if (dogRunDistance >= runDistance){
            super.run(runDistance);
        } else {
            System.out.printf("Собака не может пробежать %d м.%n", runDistance);
        }
    }
}