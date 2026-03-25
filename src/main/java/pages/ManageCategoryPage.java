package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import constant.Constant;
import utilities.FileUploadUtilities;

public class ManageCategoryPage {

    public WebDriver driver;

    @FindBy(xpath = "//p[normalize-space()='Manage Category']/ancestor::div[contains(@class,'small-box')]//a")
    WebElement manageCategoryMoreInfo;

    @FindBy(xpath = "//a[contains(@class,'btn-danger')]")
    WebElement newButton;

    @FindBy(xpath = "//input[@name='category']")
    WebElement categoryField;

    @FindBy(xpath = "//li[@id='134-selectable']")
	//WebElement discountGroup;
    WebElement discountOption;

    @FindBy(xpath = "//input[@name='main_img']")
    WebElement fileUpload;

    @FindBy(xpath = "//button[@name='create']")
    WebElement saveButton;

    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    WebElement successAlert;

    public ManageCategoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public ManageCategoryPage clickManageCategoryMoreInfo() {
        manageCategoryMoreInfo.click();
        return this;
    }

    public ManageCategoryPage clickNew() {
        newButton.click();
        return this;
    }

    public ManageCategoryPage enterCategory(String category) {
        categoryField.sendKeys(category);
        return this;
    }

    public ManageCategoryPage selectDiscountGroup() {
        discountOption.click();
        return this;
    }

    public ManageCategoryPage uploadImage() {
        FileUploadUtilities upload = new FileUploadUtilities();
        upload.sendKeys(fileUpload, Constant.FILEINPUT); // ✅ correct method
        return this;
    }

    public ManageCategoryPage clickSave() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", saveButton);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));

        saveButton.click();
        return this;
    }

    public boolean isAlertDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(successAlert));
            return successAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}