import lesson_7_testng.Factorial;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FactorialTest extends Assert {
    private Factorial factorial;

    @BeforeMethod
    public void setUp() {
        this.factorial = new Factorial();
    }

    @DataProvider(name = "factorialData")
    public Object[][] factorialData() {
        return new Object[][]{
                {0, 1},
                {1, 1},
                {2, 2},
                {5, 120}
        };
    }

    @Test(dataProvider = "factorialData")
    public void positiveFactorialTest(int input, int expected) {
        assertEquals(factorial.calculate(input), expected);
    }

    @Test
    public void negativeFactorialTest() {
        assertThrows(IllegalArgumentException.class, () -> factorial.calculate(-1));
    }
}