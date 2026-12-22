package lesson_9;

import lesson_9.core.BaseSeleniumTest;
import lesson_9.pages.MainPage;
import lesson_9.pages.blocks.PaySection;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class PaySectionTest extends BaseSeleniumTest {
    private PaySection paySection;

    @BeforeEach
    public void setUp() {
        super.setUp();
        MainPage mainPage = new MainPage();
        mainPage.open();
        mainPage.clickButtonCookieAgree();
        assertTrue(mainPage.isPaySectionDisplayed());
        paySection = mainPage.getPaySection();
    }

    @Test
    public void payWrapperTitleTest() {
        log.info("Pay Wrapper Title Test");
        String actualTitle = paySection.getPayWrapperTitle().replaceAll("\\s+", " ").strip().toUpperCase(Locale.ROOT);
        assertEquals(paySection.getExpectTitle(), actualTitle);
        log.info("Pay Wrapper Title Test successful");
    }

    @Test
    public void payPartnersTest() {
        log.info("Pay Partners Test");
        List<WebElement> listPaySection = paySection.getPayPartners();
        Set<String> actualPayPartners = new HashSet<>();
        assertFalse(listPaySection.isEmpty());
        for (WebElement payPartner : listPaySection) {
            assertTrue(payPartner.isDisplayed());
            String actualPartnerName = Objects.requireNonNull(payPartner.getAttribute("alt")).toLowerCase(Locale.ROOT).strip();
            actualPayPartners.add(actualPartnerName);
            assertTrue(paySection.getExpectPayPartners().contains(actualPartnerName));
        }
        assertTrue(actualPayPartners.containsAll(paySection.getExpectPayPartners()));
        log.info("Pay Partners Test successful");
    }

    @Test
    public void linkHelpPaySectionTestA() {
        log.info("Link Help Pay Section Test A");
        String actualTitle = paySection.getTitleLinkHelpPaySection();
        assertEquals(paySection.getExpectTitleLinkHelpPaySection(), actualTitle);
        log.info("Link Help Pay Section Test A successful");
    }

    @Test
    public void linkHelpPaySectionTestB() {
        log.info("Link Help Pay Section Test B");
        paySection.openLinkHelpPaySection();
        String url = driver.getCurrentUrl();
        assertTrue(Objects.requireNonNull(url).contains(ConfigProvider.URL_HELP_PAY_SECTION));
        log.info("Link Help Pay Section Test B successful");
    }

    @Test
    public void payCommunicationKROKTest() {
        log.info("Pay Communication KROK Test");
        paySection.enterInputPayForm(PaySection.headersOption.COMMUNICATION, ConfigProvider.TEL_TESTUSER, "123", PaySection.payButtonOption.KROK);
        paySection.switchToFrame(paySection.getIframePaymentWidget());
        paySection.waitVisibilityOfWE(paySection.getAppWrapperContent());
        assertTrue(paySection.getAppWrapperContent().isDisplayed());
        log.info("Pay Communication KROK Test successful");
    }
}