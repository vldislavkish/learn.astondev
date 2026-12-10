package lesson_6.task_2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class TelephoneDirectory {
    private Map<String, Set<String>> telDir = new HashMap<>();

    public void add(String lastName, String tel) {
        telDir.computeIfAbsent(lastName.toLowerCase(), k -> new HashSet<>()).add(tel);
    }

    public void get(String lastName) {
        if (telDir.containsKey(lastName.toLowerCase())) {
            var list = telDir.get(lastName.toLowerCase());
            System.out.printf("Номер(а) телефона(ов) %s: ", lastName);
            for (String tel : list) {
                System.out.printf("%s ", tel);
            }
            System.out.println();
        } else {
            System.out.printf("У %s не записан(ы) номер(а) телефона(ов)%n", lastName);
        }
    }
}
