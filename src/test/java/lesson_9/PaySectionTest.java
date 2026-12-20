package lesson_9;

import lesson_9.core.BaseSeleniumTest;
import lesson_9.pages.MainPage;
import lesson_9.pages.blocks.PaySection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PaySectionTest extends BaseSeleniumTest {
    private PaySection paySection;

    @BeforeEach
    public void setUp(){
        super.setUp();
        MainPage mainPage = new MainPage();
        mainPage.open();
        paySection = mainPage.getPaySection();
    }

    @Test
    public void payWrapperTitle() {
        String actualTitle = paySection.getPayWrapperTitle().replaceAll("\\s+", " ").strip();
        assertFalse(actualTitle.isBlank());
        assertEquals(paySection.expectTitle, actualTitle);
    }
}
