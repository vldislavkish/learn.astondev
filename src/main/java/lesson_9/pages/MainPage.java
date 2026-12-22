package lesson_9.pages;

import lesson_9.ConfigProvider;
import lesson_9.core.BaseSeleniumPage;
import lesson_9.pages.blocks.PaySection;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends BaseSeleniumPage {
    @FindBy(id = "pay-section")
    private WebElement paySection;
    @FindBy(xpath = "//button[@class=\"btn btn_black cookie__ok\"]")
    private WebElement buttonCookieAgree;

    public MainPage() {
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(ConfigProvider.URL);
    }

    public PaySection getPaySection() {
        return new PaySection();
    }

    public boolean isPaySectionDisplayed() {
        return paySection.isDisplayed();
    }

    public void clickButtonCookieAgree() {
        if (buttonCookieAgree.isEnabled()) {
            buttonCookieAgree.click();
        }
    }
}
