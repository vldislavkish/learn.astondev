package lesson_6.task_2;

public class Main {
    public static void main(String[] args) {
        TelephoneDirectory directory = new TelephoneDirectory();

        directory.get("Иванов");

        directory.add("Иванов", "+7-900-111-22-33");
        directory.get("Иванов");

        directory.add("Иванов", "+7-900-444-55-66");
        directory.add("Иванов", "+7-900-777-88-99");
        directory.get("Иванов");

        directory.add("Петров", "+7-901-100-20-30");
        directory.add("петров", "+7-901-400-50-60");
        directory.get("ПЕТРОВ");

        directory.add("Иванов", "+7-900-111-22-33");
        directory.get("Иванов");

        directory.get("Сидоров");
    }
}