package lesson_5;

public class MyArraySizeException extends Exception {
    public MyArraySizeException() {
    }

    public MyArraySizeException(String message, Throwable cause) {
        super(message, cause);
    }

    public MyArraySizeException(String message) {
        super(message);
    }

    public MyArraySizeException(Throwable cause) {
        super(cause);
    }
}
