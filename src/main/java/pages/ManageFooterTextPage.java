package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

public class ManageFooterTextPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ManageFooterTextPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 🔹 Locators
    @FindBy(xpath = "//p[contains(text(),'Footer')]//following::a[contains(@href,'list-footertext')]")
    WebElement moreInfoFooterText;

    @FindBy(xpath = "//textarea[@id='content']")
    WebElement addressField;

    @FindBy(xpath = "//input[@id='email']")
    WebElement emailField;

    @FindBy(xpath = "//input[@id='phone']")
    WebElement phoneField;

    @FindBy(xpath = "//button[@name='Update']")
    WebElement updateButton;

    @FindBy(xpath = "//a[@class='btn btn-default btn-fix']")
    WebElement resetButton;

    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    WebElement successMessage;

    // 🔹 Actions

    public void clickMoreInfoFooterText() {
        wait.until(ExpectedConditions.elementToBeClickable(moreInfoFooterText)).click();
    }

    public void clickEditButton(int rowNumber) {
        By editXpath = By.xpath("//table//tbody//tr[" + rowNumber + "]//a[contains(@href,'Footertext/edit')]");
        wait.until(ExpectedConditions.elementToBeClickable(editXpath)).click();
    }

    public void updateFooterText(String address, String email, String phone) {

        wait.until(ExpectedConditions.visibilityOf(addressField)).clear();
        addressField.sendKeys(address);

        emailField.clear();
        emailField.sendKeys(email);

        phoneField.clear();
        phoneField.sendKeys(phone);
    }

    public void clickUpdateButton() {
        wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();

        // wait for success message
        wait.until(ExpectedConditions.visibilityOf(successMessage));
    }

    public void clickResetButton() {
        wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();

        // wait for navigation
        wait.until(ExpectedConditions.urlContains("list-footertext"));
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.textToBePresentInElement(
                successMessage, "Footer Text Updated Successfully"));
        return successMessage.getText();
    }
}