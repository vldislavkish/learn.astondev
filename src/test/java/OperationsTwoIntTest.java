import lesson_7_junit_5.OperationsTwoInt;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;


class OperationsTwoIntTest {
    private OperationsTwoInt operations;

    @BeforeEach
    void setUp() {
        this.operations = new OperationsTwoInt();
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "2,  3,  5",
            "-2, -3, -5",
            "5,  -3, 2",
            "0,  7,  7"
    })
    void addTest(int a, int b, int expected) {
        assertEquals(expected, operations.add(a, b));
    }

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({
            "5,  3,  2",
            "3,  5,  -2",
            "-2, -5, 3",
            "0,  4,  -4"
    })
    void subtractTest(int a, int b, int expected) {
        assertEquals(expected, operations.subtract(a, b));
    }

    @ParameterizedTest(name = "{0} * {1} = {2}")
    @CsvSource({
            "2,  3,  6",
            "-2, 4,  -8",
            "-2, -4, 8",
            "0,  10, 0"
    })
    void multiplyTest(int a, int b, int expected) {
        assertEquals(expected, operations.multiply(a, b));
    }

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({
            "6,   3,  2",
            "-8,  4,  -2",
            "-10, -2, 5",
            "0,   5,  0"
    })
    void divideTest(int a, int b, int expected) {
        assertEquals(expected, operations.divide(a, b));
    }

    @Test
    void divideByZeroTest() {
        assertThrows(IllegalArgumentException.class, () -> operations.divide(5, 0));
    }
}