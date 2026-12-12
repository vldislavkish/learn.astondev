import lesson_7_junit_5.ComparisonTwoInt;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ComparisonTwoIntTest {
    private ComparisonTwoInt comparison;

    @BeforeEach
    void setUp() {
        this.comparison = new ComparisonTwoInt();
    }

    @ParameterizedTest(name = "more({0}, {1}) -> {2}")
    @CsvSource({
            "2,  1,  true",
            "-1, -2, true",
            "2,  -1, true",
            "2,  0,  true",
            "0,  -1, true",
            "1,  1,  false",
            "0,  0,  false",
            "-1, -1, false",
            "1,  2,  false",
            "-2, -1, false",
            "-1, 2,  false",
            "0,  1,  false"
    })
    void comparisonMoreTest(int a, int b, boolean expected) {
        assertEquals(expected, comparison.more(a, b));
    }

    @ParameterizedTest(name = "less({0}, {1}) -> {2}")
    @CsvSource({
            "1,  2,  true",
            "-2, -1, true",
            "-1, 2,  true",
            "0,  1,  true",
            "-1, 0,  true",
            "1,  1,  false",
            "0,  0,  false",
            "-1, -1, false",
            "2,  1,  false",
            "-1, -2, false",
            "2,  -1, false",
            "0,  -1, false"
    })
    void comparisonLessTest(int a, int b, boolean expected) {
        assertEquals(expected, comparison.less(a, b));
    }

    @ParameterizedTest(name = "equal({0}, {1}) -> {2}")
    @CsvSource({
            "1,  1,  true",
            "-1, -1, true",
            "0,  0,  true",
            "2,  1,  false",
            "1,  2,  false",
            "-1, -2, false",
            "-2, -1, false",
            "2,  0,  false",
            "0,  1,  false"
    })
    void comparisonEqualTest(int a, int b, boolean expected) {
        assertEquals(expected, comparison.equal(a, b));
    }
}
