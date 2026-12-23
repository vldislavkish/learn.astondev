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
    public void payConnectionKROKTest() {
        log.info("Pay Communication KROK Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        assertTrue(buttonHeader.isEnabled());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        assertTrue(listHeaders.isEnabled());
        WebElement header = PaySection.headersOption.CONNECTION.getWEHeader();
        assertTrue(header.isEnabled());
        header.click();
        WebElement phoneField = PaySection.fieldsPhone.CONNECTION.getWEField();
        assertTrue(phoneField.isEnabled());
        phoneField.clear();
        phoneField.sendKeys(ConfigProvider.TEL_TESTUSER);
        WebElement sumField = PaySection.fieldsSum.CONNECTION.getWEField();
        assertTrue(sumField.isEnabled());
        sumField.clear();
        sumField.sendKeys("123");
        WebElement buttonPay = PaySection.payButtonOption.KROK.getWEButton();
        assertTrue(buttonPay.isEnabled());
        buttonPay.click();
        paySection.switchToFrame(paySection.getIframePaymentWidget());
        paySection.waitVisibilityOfWE(paySection.getAppWrapperContent());
        assertTrue(paySection.getAppWrapperContent().isDisplayed());
        log.info("Pay Communication KROK Test successful");
    }

    @Test
    public void payConnectionCardTest() {
        log.info("Pay Communication Card Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        assertTrue(buttonHeader.isEnabled());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        assertTrue(listHeaders.isEnabled());
        WebElement header = PaySection.headersOption.CONNECTION.getWEHeader();
        assertTrue(header.isEnabled());
        header.click();
        WebElement phoneField = PaySection.fieldsPhone.CONNECTION.getWEField();
        assertTrue(phoneField.isEnabled());
        phoneField.clear();
        phoneField.sendKeys(ConfigProvider.TEL_TESTUSER);
        WebElement sumField = PaySection.fieldsSum.CONNECTION.getWEField();
        assertTrue(sumField.isEnabled());
        PaySection.fieldsSum.CONNECTION.enterSum(123);
        WebElement buttonPay = PaySection.payButtonOption.CARD.getWEButton();
        assertTrue(buttonPay.isEnabled());
        buttonPay.click();
        paySection.switchToFrame(paySection.getIframePaymentWidget());
        paySection.waitVisibilityOfWE(paySection.getAppWrapperContent());
        assertTrue(paySection.getAppWrapperContent().isDisplayed());
        log.info("Pay Communication Card Test successful");
    }

    @Test
    public void payCommunicationEmptyFieldsTest() {
        log.info("Pay Communication Empty Fields Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        assertTrue(buttonHeader.isEnabled());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        assertTrue(listHeaders.isEnabled());
        WebElement header = PaySection.headersOption.CONNECTION.getWEHeader();
        assertTrue(header.isEnabled());
        header.click();
        WebElement phoneField = PaySection.fieldsPhone.CONNECTION.getWEField();
        assertTrue(phoneField.isEnabled());
        phoneField.clear();
        phoneField.sendKeys("");
        WebElement sumField = PaySection.fieldsSum.CONNECTION.getWEField();
        assertTrue(sumField.isEnabled());
        sumField.clear();
        sumField.sendKeys("");
        WebElement buttonPay = PaySection.payButtonOption.CARD.getWEButton();
        assertTrue(buttonPay.isEnabled());
        buttonPay.click();
        assertTrue(PaySection.fieldsPhone.CONNECTION.getWEInvalidField().isDisplayed());
        assertTrue(PaySection.fieldsSum.CONNECTION.getWEInvalidField().isDisplayed());
        log.info("Pay Communication Empty Fields Test successful");
    }

    @Test
    public void fieldsTextConnectionTest() {
        log.info("Fields Text Connection Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        assertTrue(buttonHeader.isEnabled());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        assertTrue(listHeaders.isEnabled());
        WebElement header = PaySection.headersOption.CONNECTION.getWEHeader();
        assertTrue(header.isEnabled());
        header.click();
        assertEquals(
                PaySection.fieldsPhone.CONNECTION.getTextField(),
                paySection.getFieldsText().get("connection").get("phone")
        );
        assertEquals(
                PaySection.fieldsSum.CONNECTION.getTextField(),
                paySection.getFieldsText().get("connection").get("sum")
        );
        assertEquals(
                PaySection.fieldEmail.CONNECTION.getTextField(),
                paySection.getFieldsText().get("connection").get("email")
        );
        log.info("Fields Text Connection Test successful");
    }

    @Test
    public void fieldsTextInternetTest() {
        log.info("Fields Text Internet Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        assertTrue(buttonHeader.isEnabled());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        assertTrue(listHeaders.isEnabled());
        WebElement header = PaySection.headersOption.INTERNET.getWEHeader();
        assertTrue(header.isEnabled());
        header.click();
        assertEquals(
                PaySection.fieldsPhone.INTERNET.getTextField(),
                paySection.getFieldsText().get("internet").get("phone")
        );
        assertEquals(
                PaySection.fieldsSum.INTERNET.getTextField(),
                paySection.getFieldsText().get("internet").get("sum")
        );
        assertEquals(
                PaySection.fieldEmail.INTERNET.getTextField(),
                paySection.getFieldsText().get("internet").get("email")
        );
        log.info("Fields Text Internet Test successful");
    }

    @Test
    public void fieldsTextInstallmentTest() {
        log.info("Fields Text Installment Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        buttonHeader.isEnabled();
        assertTrue(buttonHeader.isDisplayed());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        listHeaders.isEnabled();
        assertTrue(listHeaders.isDisplayed());
        WebElement header = PaySection.headersOption.INSTALLMENT.getWEHeader();
        header.isEnabled();
        assertTrue(header.isDisplayed());
        header.click();
        assertEquals(
                PaySection.fieldScore.INSTALLMENT.getTextField(),
                paySection.getFieldsText().get("installment").get("score")
        );
        assertEquals(
                PaySection.fieldsSum.INSTALLMENT.getTextField(),
                paySection.getFieldsText().get("installment").get("sum")
        );
        assertEquals(
                PaySection.fieldEmail.INTERNET.getTextField(),
                paySection.getFieldsText().get("installment").get("email")
        );
        log.info("Fields Text Installment Test successful");
    }

    @Test
    public void fieldsTextArrearsTest() {
        log.info("Fields Text Arrears Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        buttonHeader.isEnabled();
        assertTrue(buttonHeader.isDisplayed());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        listHeaders.isEnabled();
        assertTrue(listHeaders.isDisplayed());
        WebElement header = PaySection.headersOption.ARREARS.getWEHeader();
        header.isEnabled();
        assertTrue(header.isDisplayed());
        header.click();
        assertEquals(
                PaySection.fieldScore.ARREARS.getTextField(),
                paySection.getFieldsText().get("arrears").get("score")
        );
        assertEquals(
                PaySection.fieldsSum.ARREARS.getTextField(),
                paySection.getFieldsText().get("arrears").get("sum")
        );
        assertEquals(
                PaySection.fieldEmail.ARREARS.getTextField(),
                paySection.getFieldsText().get("arrears").get("email")
        );
    }

    @Test
    public void appWrapperContentTest() {
        log.info("App Wrapper Content Test");
        WebElement buttonHeader = paySection.getButtonSelectHeader();
        assertTrue(buttonHeader.isEnabled());
        buttonHeader.click();
        WebElement listHeaders = paySection.getHeaderList();
        assertTrue(listHeaders.isEnabled());
        WebElement header = PaySection.headersOption.CONNECTION.getWEHeader();
        header.isEnabled();
        assertTrue(header.isDisplayed());
        header.click();
        WebElement phoneField = PaySection.fieldsPhone.CONNECTION.getWEField();
        assertTrue(phoneField.isEnabled());
        phoneField.clear();
        phoneField.sendKeys(ConfigProvider.TEL_TESTUSER);
        WebElement sumField = PaySection.fieldsSum.CONNECTION.getWEField();
        assertTrue(sumField.isEnabled());
        double sum = 123;
        PaySection.fieldsSum.CONNECTION.enterSum(sum);
        WebElement buttonPay = PaySection.payButtonOption.CARD.getWEButton();
        assertTrue(buttonPay.isEnabled());
        buttonPay.click();
        paySection.switchToFrame(paySection.getIframePaymentWidget());
        paySection.waitVisibilityOfWE(paySection.getAppWrapperContent());
        assertTrue(paySection.getAppWrapperContent().isDisplayed());
        assertEquals(String.format(Locale.US, "%.2f BYN", sum), paySection.getSumModalField().getText());
        assertEquals(String.format(
                "Оплата: Услуги связи Номер:375%s", ConfigProvider.TEL_TESTUSER
        ), paySection.getDescriptionModalField().getText());
        assertEquals(paySection.getButtonPayModalField().getText(), String.format(Locale.US, "Оплатить %.2f BYN", sum));
        assertEquals("Номер карты", paySection.getNumCardMF().getText());
        assertEquals("Срок действия", paySection.getValPeriodMF().getText());
        assertEquals("CVC",  paySection.getCvcMF().getText());
        assertEquals("Имя и фамилия на карте", paySection.getNameMF().getText());
    }
}