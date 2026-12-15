package lesson_7_junit_5;

public class Factorial {

    public int calculate(int n) {
        if (n >= 0) {
            if (n == 0) {
                return 1;
            } else {
                int res = 1;
                while (n != 0) {
                    res *= n;
                    n--;
                }
                return res;
            }
        } else {
            throw new IllegalArgumentException("Выберите число больше нуля");
        }
    }
}
