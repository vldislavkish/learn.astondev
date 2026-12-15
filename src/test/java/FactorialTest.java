import lesson_7_junit_5.Factorial;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {
    private Factorial factorial;

    @BeforeEach
    void setUp() {
        this.factorial = new Factorial();
    }

    @Test
    void positiveFactorialTest() {
        assertAll(() -> assertEquals(1, factorial.calculate(0)),
                () -> assertEquals(1, factorial.calculate(1)),
                () -> assertEquals(2, factorial.calculate(2)),
                () -> assertEquals(120, factorial.calculate(5)));
    }

    @Test
    void negativeFactorialTest() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(-1));
    }
}
