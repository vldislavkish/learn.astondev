import lesson_7_junit_5.Factorial;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {
    private Factorial factorial;

    @BeforeEach
    public void setUp() {
        this.factorial = new Factorial();
    }

    @Test
    public void positiveFactorialTest() {
        int[] nums = {0, 1, 2, 5};
        assertAll("nums",
                () -> assertEquals(1, factorial.calculate(nums[0])),
                () -> assertEquals(1, factorial.calculate(nums[1])),
                () -> assertEquals(2, factorial.calculate(nums[2])),
                () -> assertEquals(120, factorial.calculate(nums[3])));
    }

    @Test
    public void negativeFactorialTest() {
        assertThrows(IllegalArgumentException.class,
                () -> factorial.calculate(-1));
    }
}
