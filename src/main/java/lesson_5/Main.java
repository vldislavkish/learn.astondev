package lesson_5;

public class Main {
    public static void main(String[] args) {
        String[][] validMatrix = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] invalidMatrix1 = {
                {"1", "2", "3"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] invalidMatrix2 = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
        };

        String[][] invalidMatrix3 = {
                {"1", "2", "3", "4"},
                {"5", "asd", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        runScenario(validMatrix, invalidMatrix1, invalidMatrix2, invalidMatrix3);

        try {
            int i = 3;
            int j = 10;
            System.out.printf("Значение в строке %s столбца %s равно %s%n", i, j, validMatrix[i][j]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void runScenario(String[][]... matrices) {
        for (String[][] matrix : matrices) {
            try {
                int sum = MatrixSumCalculator.calculateSum(matrix);
                System.out.println("Сумма элементов массива: " + sum);
            } catch (MyArraySizeException | MyArrayDataException e) {
                System.out.println("Ошибка при обработке массива: " + e.getMessage());
            }
        }
    }
}