package lesson_5;

public class MyArrayDataException extends Exception {
    public MyArrayDataException() {
    }

    public MyArrayDataException(String message, Throwable cause) {
        super(message, cause);
    }

    public MyArrayDataException(String message) {
        super(message);
    }

    public MyArrayDataException(Throwable cause) {
        super(cause);
    }
}
