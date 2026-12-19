package lesson_8.pages;

import lesson_8.ConfigProvider;
import lesson_8.core.BaseSeleniumPage;
import lesson_8.pages.blocks.PaySection;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends BaseSeleniumPage {
    @FindBy(id = "pay-section")
    private WebElement paySection;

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
}
