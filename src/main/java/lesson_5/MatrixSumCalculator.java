package lesson_5;

public class MatrixSumCalculator {
    private static final int ROWS = 4;
    private static final int COLS = 4;

    public static int calculateSum(String[][] array) throws MyArraySizeException, MyArrayDataException {
        int sum = 0;
        if (array.length != ROWS) throw new MyArraySizeException(
                String.format("Неверное кол-во строк. Необходимо %d, передано %d", ROWS, array.length)
        );
        for (int i = 0; i < array.length; i++) {
            if (array[i].length != COLS) throw new MyArraySizeException(
                    String.format("Неверное кол-во столбцов. " +
                            "Необходимо %d, в %d строку передано %d столбцов", COLS, i + 1, array[i].length)
            );
            for (int j = 0; j < array[i].length; j++) {
                try {
                    int value = Integer.parseInt(array[i][j]);
                    sum += value;
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            String.format("Ошибка в ячейке [%d][%d]: " +
                                    "значение '%s' не является целым числом", i, j, array[i][j])
                    );
                }
            }
        }
        return sum;
    }
}
