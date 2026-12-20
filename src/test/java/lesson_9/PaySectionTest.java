package lesson_9;

import lesson_9.core.BaseSeleniumTest;
import lesson_9.pages.MainPage;
import lesson_9.pages.blocks.PaySection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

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
    public void payWrapperTitleTest() {
        String actualTitle = paySection.getPayWrapperTitle().replaceAll("\\s+", " ").strip();
        assertFalse(actualTitle.isBlank());
        assertEquals(PaySection.expectTitle, actualTitle);
    }

    @Test
    public void payPartnersTest() {
        List<WebElement> listPaySection = paySection.getPayPartners();
        assertFalse(listPaySection.isEmpty());

        for (WebElement payPartner : listPaySection) {
            String actualPartnerName = payPartner.getAttribute("alt").toLowerCase(Locale.ROOT).strip();
            assertTrue(PaySection.expectPayPartners.contains(actualPartnerName));
        }
    }
}
