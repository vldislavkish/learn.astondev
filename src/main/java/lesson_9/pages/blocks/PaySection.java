package lesson_9.pages.blocks;

import lesson_9.ConfigProvider;
import lesson_9.core.BaseSeleniumPage;
import lombok.Getter;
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
    @FindBy(xpath = "//*[@id=\"pay-connection\"]//*[@data-method=\"krok\"]")
    private WebElement payButtonKROK;
    @FindBy(xpath = "//*[@id=\"pay-connection\"]//*[@data-method=\"card\"]")
    private WebElement payButtonCard;

    public PaySection() {
        PageFactory.initElements(driver, this);
    }

    public String getPayWrapperTitle() {
        return payWrapperTitle.getText();
    }

    public List<WebElement> getPayPartners() {
        return payPartners;
    }

    public String getTitleLinkHelpPaySection() {
        return linkHelpPaySection.getText();
    }

    public void openLinkHelpPaySection() {
        linkHelpPaySection.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains(ConfigProvider.URL_HELP_PAY_SECTION));
    }

    public void enterPhone(String phone) {
        fieldPhone.clear();
        fieldPhone.sendKeys(phone);
    }

    public void clickPayButtonKROK() {
        payButtonKROK.click();
    }

    public void clickPayButtonCard() {
        payButtonCard.click();
    }
}
