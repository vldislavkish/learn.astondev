package lesson_8;

import lesson_8.core.BaseSeleniumTest;
import lesson_8.pages.MainPage;
import lesson_8.pages.blocks.PaySection;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class PaySectionTest extends BaseSeleniumTest {

    @Test
    public void payWrapperTitle() {
        MainPage mainPage = new MainPage();
        mainPage.open();
        PaySection paySection = mainPage.getPaySection();
        String title = paySection.getPayWrapperTitle();
        assertFalse(title.isBlank());
        System.out.println("Title: " + title);
    }
}
