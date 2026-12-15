import lesson_7_junit_5.AreaTriangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class AreaTriangleTest {
    private AreaTriangle triangle;

    @BeforeEach
    void setUp() {
        this.triangle = new AreaTriangle();
    }

    @ParameterizedTest
    @CsvSource({
            "3, 4, 5, 6",
            "5, 12, 13, 30",
            "5, 5, 6, 12",
            "13, 14, 15, 84",
            "1.5, 2, 2.5, 1.5"
    })
    void positiveAreaTriangleTest(double a, double b, double c, double expectedRes) {
        assertEquals(expectedRes, triangle.calculate(a, b, c));
    }

    @ParameterizedTest(name = "a={0}, b={1}, c={2} -> IllegalArgumentException")
    @CsvSource({
            "3, 2, 1", // b + c = a
            "5, 2, 1", // b + c < a
            "2, 3, 1", // a + c = b
            "2, 5, 1", // a + c < b
            "1, 2, 3", // a + b = c
            "1, 2, 5", // a + b < c
            "0, 3, 4", // a = 0
            "-1, 4, 5", // a = -1
            "2, 0, 3", // b = 0
            "2, -1, 3", // b = -1
            "4, 3, 0", // c = 0
            "4, 3, -1" // c = -1
    })
    void negativeAreaTriangleTest(double a, double b, double c) {
        assertThrows(IllegalArgumentException.class, () -> triangle.calculate(a, b, c));
    }
}
