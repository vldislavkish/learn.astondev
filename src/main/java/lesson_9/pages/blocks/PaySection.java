package lesson_9.pages.blocks;

import lesson_9.core.BaseSeleniumPage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.Set;

public class PaySection extends BaseSeleniumPage {
    public static final String expectTitle = "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ";
    public static final Set<String> expectPayPartners = Set.of("visa", "mastercard", "белкарт", "крок");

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

    public void setLinkHelpPaySection() {
        linkHelpPaySection.click();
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
