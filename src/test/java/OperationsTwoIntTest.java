import lesson_7_testng.OperationsTwoInt;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OperationsTwoIntTest extends Assert {
    private OperationsTwoInt operations;

    @BeforeMethod
    public void setUp() {
        this.operations = new OperationsTwoInt();
    }

    @DataProvider(name = "addData")
    public Object[][] addData() {
        return new Object[][]{
                {2, 3, 5},
                {-2, -3, -5},
                {5, -3, 2},
                {0, 7, 7}
        };
    }

    @DataProvider(name = "subtractData")
    public Object[][] subtractData() {
        return new Object[][]{
                {5, 3, 2},
                {3, 5, -2},
                {-2, -5, 3},
                {0, 4, -4}
        };
    }

    @DataProvider(name = "multiplyData")
    public Object[][] multiplyData() {
        return new Object[][]{
                {2, 3, 6},
                {-2, 4, -8},
                {-2, -4, 8},
                {0, 10, 0}
        };
    }

    @DataProvider(name = "divideData")
    public Object[][] divideData() {
        return new Object[][]{
                {6, 3, 2},
                {-8, 4, -2},
                {-10, -2, 5},
                {0, 5, 0}
        };
    }

    @Test(dataProvider = "addData")
    public void addTest(int a, int b, int expected) {
        assertEquals(operations.add(a, b), expected);
    }

    @Test(dataProvider = "subtractData")
    public void subtractTest(int a, int b, int expected) {
        assertEquals(operations.subtract(a, b), expected);
    }

    @Test(dataProvider = "multiplyData")
    public void multiplyTest(int a, int b, int expected) {
        assertEquals(operations.multiply(a, b), expected);
    }

    @Test(dataProvider = "divideData")
    public void divideTest(int a, int b, int expected) {
        assertEquals(operations.divide(a, b), expected);
    }

    @Test
    public void divideByZeroTest() {
        assertThrows(IllegalArgumentException.class, () -> operations.divide(5, 0));
    }
}