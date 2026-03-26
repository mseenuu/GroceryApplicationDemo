package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminUserPage {

	public WebDriver driver;
	WebDriverWait wait;

	public AdminUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "//p[normalize-space()='Admin Users']/ancestor::div[contains(@class,'small-box')]")
	WebElement adminUsers;

	@FindBy(xpath = "//p[normalize-space()='Admin Users']/ancestor::div[contains(@class,'small-box')]//a")
	WebElement adminMoreInfo;

	@FindBy(xpath = "//a[@onclick='click_button(1)']")
	WebElement newButton;

	@FindBy(xpath = "//input[@id='username']")
	WebElement usernameField;

	@FindBy(xpath = "//input[@id='password']")
	WebElement passwordField;

	@FindBy(xpath = "//select[@id='user_type']")
	WebElement userTypeDropdown;

	@FindBy(xpath = "//button[@name='Create']")
	WebElement saveButton;

	@FindBy(xpath = "//div[contains(@class,'alert-success')]")
	WebElement alertMessage;

	public boolean isAdminUserDisplayed() {
		return adminUsers.isDisplayed();
	}

	public void clickAdminMoreInfo() {
		wait.until(ExpectedConditions.elementToBeClickable(adminMoreInfo)).click();
	}

	public void clickNewButton() {
		wait.until(ExpectedConditions.elementToBeClickable(newButton)).click();
	}
	

	public void enterUsername(String username) {
		wait.until(ExpectedConditions.visibilityOf(usernameField)).clear();
		usernameField.sendKeys(username);
	}

	public void enterPassword(String password) {
		passwordField.clear();
		passwordField.sendKeys(password);
	}

	public AdminUserPage selectUserType(String userType) {
		Select select = new Select(userTypeDropdown);
		select.selectByVisibleText(userType);
		return this;
	}

	public void clickSaveButton() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);

		wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
		wait.until(ExpectedConditions.visibilityOf(alertMessage));
	}

	public boolean isAlertDisplayed() {
		return alertMessage.isDisplayed();
	}

	public String getAlertText() {
		return alertMessage.getText();
	}
}
