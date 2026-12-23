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
import java.util.Map;
import java.util.Set;

@Getter
public class PaySection extends BaseSeleniumPage {

    public PaySection() {
        PageFactory.initElements(driver, this);
    }

    private final String expectTitle = "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ";
    private final Set<String> expectPayPartners = Set.of("visa", "mastercard", "белкарт", "крок");
    private final String expectTitleLinkHelpPaySection = "Подробнее о сервисе";
    private final Map<String, Map<String, String>> fieldsText = Map.of(
            "connection", Map.of(
                    "phone", "Номер телефона",
                    "sum", "Сумма",
                    "email", "E-mail для отправки чека"
            ),
            "internet", Map.of(
                    "phone", "Номер абонента",
                    "sum", "Сумма",
                    "email", "E-mail для отправки чека"
            ),
            "installment", Map.of(
                    "score", "Номер счета на 44",
                    "sum", "Сумма",
                    "email", "E-mail для отправки чека"
            ),
            "arrears", Map.of(
                    "score", "Номер счета на 2073",
                    "sum", "Сумма",
                    "email", "E-mail для отправки чека"
            )
    );

    @FindBy(xpath = "//*[@class='pay__wrapper']//h2")
    private WebElement payWrapperTitle;
    @FindBy(xpath = "//*[@class='pay__partners']//ul/li/img")
    private List<WebElement> payPartners;
    @FindBy(xpath = "//*[@id='pay-section']//a[contains(@href, 'poryadok-oplaty-i-bezopasnost')]")
    private WebElement linkHelpPaySection;
    @FindBy(xpath = "//*[@id=\"pay-connection\"]//*[@data-method=\"krok\"]")
    private WebElement payButtonKROK;
    @FindBy(xpath = "//*[@id=\"pay-connection\"]//*[@data-method=\"card\"]")
    private WebElement payButtonCard;
    @FindBy(xpath = "//*[contains(@class, 'app-wrapper__content')]")
    private WebElement appWrapperContent;
    @FindBy(xpath = "//iframe[@class=\"payment-widget-iframe\"]")
    private WebElement iframePaymentWidget;
    @FindBy(xpath = "//button[@class=\"select__header\"]")
    private WebElement buttonSelectHeader;
    @FindBy(xpath = "//ul[@class=\"select__list\"]")
    private WebElement headerList;
    @FindBy(xpath = "//*[@class=\"input-wrapper input-wrapper_label-left\"]")
    private WebElement inputWrapperLeft;
    @FindBy(xpath = "//*[@class=\"input-wrapper input-wrapper_label-right\"]")
    private WebElement inputWrapperRight;
    @FindBy(xpath = "//span[@class=\"ng-star-inserted\"]")
    private WebElement sumModalField;
    @FindBy(xpath = "//div[contains(@class, 'pay-description__text')]/span")
    private WebElement descriptionModalField;
    @FindBy(xpath = "//button[@type='submit']/span")
    private WebElement buttonPayModalField;
    @FindBy(xpath = "//label[@class='ng-tns-c2312288139-2 ng-star-inserted']")
    private WebElement numCardMF;
    @FindBy(xpath = "//label[@class='ng-tns-c2312288139-4 ng-star-inserted']")
    private WebElement valPeriodMF;
    @FindBy(xpath = "//label[@class='ng-tns-c2312288139-5 ng-star-inserted']")
    private WebElement cvcMF;
    @FindBy(xpath = "//label[@class='ng-tns-c2312288139-3 ng-star-inserted']")
    private WebElement nameMF;

    public enum headersOption {
        CONNECTION("Услуги связи"),
        INTERNET("Домашний интернет"),
        INSTALLMENT("Рассрочка"),
        ARREARS("Задолженность");

        private final String text;
        private final String headerTemplate = "//p[@class=\"select__option\" and normalize-space()=\"%s\"]";

        headersOption(String text) {
            this.text = text;
        }

        public WebElement getWEHeader() {
            return PaySection.driver.findElement(By.xpath(String.format(headerTemplate, text)));
        }
    }

    public enum payButtonOption {
        KROK("krok"),
        CARD("card");

        private final String text;
        private final String payButtonTemplate = "//*[@id=\"pay-connection\"]//*[@data-method=\"%s\"]";

        payButtonOption(String text) {
            this.text = text;
        }

        public WebElement getWEButton() {
            return PaySection.driver.findElement(By.xpath(String.format(payButtonTemplate, text)));
        }
    }

    public enum fieldsPhone {
        CONNECTION(" and @id=\"connection-phone\""),
        INTERNET(" and @id=\"internet-phone\"");

        private final String text;

        fieldsPhone(String text) {
            this.text = text;
        }

        public WebElement getWEField() {
            return PaySection.driver.findElement(By.xpath(String.format("//input[@class=\"phone\"%s]", text)));
        }

        public WebElement getWEInvalidField() {
            return PaySection.driver.findElement(By.xpath(String.format("//input[@class=\"phone invalid\"%s]", text)));
        }

        public String getTextField() {
            return this.getWEField().getAttribute("placeholder");
        }
    }

    public enum fieldsSum {
        CONNECTION(" and @id=\"connection-sum\""),
        INTERNET(" and @id=\"internet-sum\""),
        INSTALLMENT(" and @id=\"instalment-sum\""),
        ARREARS(" and @id=\"arrears-sum\"");

        private final String text;

        fieldsSum(String text) {
            this.text = text;
        }

        public WebElement getWEField() {
            return PaySection.driver.findElement(By.xpath(String.format("//*[@class=\"total_rub\"%s]", text)));
        }

        public WebElement getWEInvalidField() {
            return PaySection.driver.findElement(By.xpath(String.format("//*[@class=\"total_rub invalid\"%s]", text)));
        }

        public String getTextField() {
            return this.getWEField().getAttribute("placeholder");
        }

        public void enterSum(double sum) {
            if (sum <= 0 || sum >= 500) {
                throw new IllegalArgumentException("Сумма должна быть строго больше 0 и меньше 500. Передано: \" + sum");
            }

            WebElement webElement = this.getWEField();
            webElement.clear();
            webElement.sendKeys(String.valueOf(sum));
        }
    }

    public enum fieldScore {
        INSTALLMENT(" and @id=\"score-instalment\""),
        ARREARS(" and @id=\"score-arrears\"");

        private final String text;

        fieldScore(String text) {
            this.text = text;
        }

        public WebElement getWEField() {
            return PaySection.driver.findElement(By.xpath(String.format("//*[@class=\"score\"%s]", text)));
        }

        public WebElement getWEInvalidField() {
            return PaySection.driver.findElement(By.xpath(String.format("//*[@class=\"score invalid\"%s]", text)));
        }

        public String getTextField() {
            return this.getWEField().getAttribute("placeholder");
        }
    }

    public enum fieldEmail {
        CONNECTION(" and @id=\"connection-email\""),
        INTERNET(" and @id=\"internet-email\""),
        INSTALLMENT(" and @id=\"instalment-email\""),
        ARREARS(" and @id=\"arrears-email\"");

        private final String text;

        fieldEmail(String text) {
            this.text = text;
        }

        public WebElement getWEField() {
            return PaySection.driver.findElement(By.xpath(String.format("//input[@class=\"email\"%s]", text)));
        }

        public String getTextField() {
            return this.getWEField().getAttribute("placeholder");
        }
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
}