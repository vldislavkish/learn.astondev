package lesson_9.pages.blocks;

import lesson_9.ConfigProvider;
import lesson_9.core.BaseSeleniumPage;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

@Getter
public class PaySection extends BaseSeleniumPage {
    private final String expectTitle = "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ";
    private final Set<String> expectPayPartners = Set.of("visa", "mastercard", "белкарт", "крок");
    private final String expectTitleLinkHelpPaySection = "Подробнее о сервисе";

    @FindBy(xpath = "//*[@class='pay__wrapper']//h2")
    private WebElement payWrapperTitle;
    @FindBy(xpath = "//*[@class='pay__partners']//ul/li/img")
    private List<WebElement> payPartners;
    @FindBy(xpath = "//*[@id='pay-section']//a[contains(@href, 'poryadok-oplaty-i-bezopasnost')]")
    private WebElement linkHelpPaySection;
    @FindBy(xpath = "//*[@id='connection-phone']")
    private WebElement fieldPhone;
    @FindBy(xpath = "//*[@id='connection-sum']")
    private WebElement fieldSum;
    @FindBy(xpath = "//*[@id=\"pay-connection\"]//*[@data-method=\"krok\"]")
    private WebElement payButtonKROK;
    @FindBy(xpath = "//*[@id=\"pay-connection\"]//*[@data-method=\"card\"]")
    private WebElement payButtonCard;
    @FindBy(xpath = "//*[contains(@class, 'app-wrapper__content')]")
    private WebElement appWrapperContent;
    @FindBy(xpath = "//iframe[@class=\"payment-widget-iframe\"]")
    private WebElement iframePaymentWidget;
    @FindBy(xpath = "//*[@class=\"select__header\"]")
    private WebElement buttonSelectHeader;
    private String headerTemplate = "//p[@class=\"select__option\" and normalize-space()=\"%s\"]";
    private String payButtonTemplate = "//*[@id=\"pay-connection\"]//*[@data-method=\"%s\"]";

    public enum headersOption {
        COMMUNICATION("Услуги связи"),
        INTERNET("Домашний интернет"),
        INSTALLMENT("Рассрочка"),
        ARREARS("Задолженность");

        private final String text;

        headersOption(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }
    }

    public enum payButtonOption {
        KROK("krok"),
        CARD("card");

        private final String text;

        payButtonOption(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }
    }

    public PaySection() {
        PageFactory.initElements(driver, this);
    }

    public String getPayWrapperTitle() {
        return payWrapperTitle.getText();
    }

    public String getTitleLinkHelpPaySection() {
        return linkHelpPaySection.getText();
    }

    public void openLinkHelpPaySection() {
        linkHelpPaySection.isEnabled();
        linkHelpPaySection.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains(ConfigProvider.URL_HELP_PAY_SECTION));
    }

    public void enterInputPayForm(headersOption header, String phone, String sum, payButtonOption payButton) {
        buttonSelectHeader.isEnabled();
        buttonSelectHeader.click();
        String xpathHeader = String.format(headerTemplate, header.getText());
        PaySection.driver.findElement(By.xpath(xpathHeader)).click();
        enterPhone(phone);
        enterSum(sum);
        String xpathPayButton = String.format(payButtonTemplate, payButton.getText());
        PaySection.driver.findElement(By.xpath(xpathPayButton)).click();
    }

    public void enterPhone(String phone) {
        fieldPhone.clear();
        fieldPhone.sendKeys(phone);
    }

    public void enterSum(String sum) {
        fieldSum.clear();
        fieldSum.sendKeys(sum);
    }
}