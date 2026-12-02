package lesson_5;

public class MatrixSumCalculator {
    private static final int ROWS = 4;
    private static final int COLS = 4;

    public static int calculateSum(String[][] array) throws MyArraySizeException, MyArrayDataException {
        if (array.length != ROWS) throw new MyArraySizeException();

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != COLS) throw new MyArraySizeException();
        }
    }
}
