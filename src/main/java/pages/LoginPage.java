package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {


    public WebDriver driver;

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement userNameField;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement signIn;

    // ✅ Success element (dashboard/profile)
    @FindBy(xpath = "//a[@data-toggle='dropdown']")
    WebElement dashboardElement;

    // ✅ Error message
    @FindBy(xpath = "//div[contains(@class,'alert-danger')]")
    WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ LOGIN METHOD (missing in your code)
    public void login(String userName, String password) {
        userNameField.clear();
        userNameField.sendKeys(userName);

        passwordField.clear();
        passwordField.sendKeys(password);

        signIn.click();
    }

    // ✅ SUCCESS CHECK (missing)
    public boolean isLoginSuccessful() {
        try {
            return dashboardElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ FAILURE CHECK (missing)
    public boolean isLoginFailed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

	}


