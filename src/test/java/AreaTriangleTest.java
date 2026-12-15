import lesson_7_testng.AreaTriangle;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AreaTriangleTest extends Assert {
    private AreaTriangle triangle;

    @BeforeMethod
    public void setUp() {
        this.triangle = new AreaTriangle();
    }

    @DataProvider(name = "validTriangleData")
    public Object[][] validTriangleData() {
        return new Object[][]{
                {3, 4, 5, 6},
                {5, 12, 13, 30},
                {5, 5, 6, 12},
                {13, 14, 15, 84},
                {1.5, 2, 2.5, 1.5}
        };
    }

    @DataProvider(name = "invalidTriangleData")
    public Object[][] invalidTriangleData() {
        return new Object[][]{
                {3, 2, 1},
                {5, 2, 1},
                {2, 3, 1},
                {2, 5, 1},
                {1, 2, 3},
                {1, 2, 5},
                {0, 3, 4},
                {-1, 4, 5},
                {2, 0, 3},
                {2, -1, 3},
                {4, 3, 0},
                {4, 3, -1}
        };
    }

    @Test(dataProvider = "validTriangleData")
    public void positiveAreaTriangleTest(double a, double b, double c, double expectedRes) {
        assertEquals(triangle.calculate(a, b, c), expectedRes);
    }

    @Test(dataProvider = "invalidTriangleData")
    public void negativeAreaTriangleTest(double a, double b, double c) {
        assertThrows(IllegalArgumentException.class, () -> triangle.calculate(a, b, c));
    }
}