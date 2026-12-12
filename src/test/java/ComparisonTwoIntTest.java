import lesson_7_testng.ComparisonTwoInt;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ComparisonTwoIntTest extends Assert {
    private ComparisonTwoInt comparison;

    @BeforeMethod
    public void setUp() {
        this.comparison = new ComparisonTwoInt();
    }

    @DataProvider(name = "moreData")
    public Object[][] moreData() {
        return new Object[][]{
                {2, 1, true},
                {-1, -2, true},
                {2, -1, true},
                {2, 0, true},
                {0, -1, true},
                {1, 1, false},
                {0, 0, false},
                {-1, -1, false},
                {1, 2, false},
                {-2, -1, false},
                {-1, 2, false},
                {0, 1, false}
        };
    }

    @DataProvider(name = "lessData")
    public Object[][] lessData() {
        return new Object[][]{
                {1, 2, true},
                {-2, -1, true},
                {-1, 2, true},
                {0, 1, true},
                {-1, 0, true},
                {1, 1, false},
                {0, 0, false},
                {-1, -1, false},
                {2, 1, false},
                {-1, -2, false},
                {2, -1, false},
                {0, -1, false}
        };
    }

    @DataProvider(name = "equalData")
    public Object[][] equalData() {
        return new Object[][]{
                {1, 1, true},
                {-1, -1, true},
                {0, 0, true},
                {2, 1, false},
                {1, 2, false},
                {-1, -2, false},
                {-2, -1, false},
                {2, 0, false},
                {0, 1, false}
        };
    }

    @Test(dataProvider = "moreData")
    public void comparisonMoreTest(int a, int b, boolean expected) {
        assertEquals(comparison.more(a, b), expected);
    }

    @Test(dataProvider = "lessData")
    public void comparisonLessTest(int a, int b, boolean expected) {
        assertEquals(comparison.less(a, b), expected);
    }

    @Test(dataProvider = "equalData")
    public void comparisonEqualTest(int a, int b, boolean expected) {
        assertEquals(comparison.equal(a, b), expected);
    }
}