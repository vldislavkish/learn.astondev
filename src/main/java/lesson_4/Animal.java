package lesson_4;


class Program {
    public static void main(String[] args) {
        Animal qwe = new Animal("qwe");
        qwe.run(123);
        qwe.swim(123);
        Animal.getCountAnimal();
    }
}


public class Animal {
    String name;
    static int countAnimal = 0;

    public Animal(String name){
        this.name = name;
        countAnimal++;
    }

    public void swim(int swimDistance){
        System.out.printf("%s проплыл %d м.%n", name, swimDistance);
    }

    public void run(int runDistance){
        System.out.printf("%s пробежал %d м.%n", name, runDistance);
    }

    public static void getCountAnimal(){
        System.out.printf("Количество животных: %d.%n", countAnimal);
    }
}
