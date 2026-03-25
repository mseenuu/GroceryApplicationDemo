package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageContactPage {
	
	

	    WebDriver driver;
	    WebDriverWait wait;

	    public ManageContactPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	   

	    @FindBy(xpath = "//p[normalize-space()='Manage Contact']/ancestor::div[contains(@class,'small-box')]")
	    WebElement manageContactTile;

	    @FindBy(xpath = "//a[@class='small-box-footer' and contains(@href,'list-contact')]")
	    WebElement manageContactMoreInfoButton;

	    @FindBy(xpath = "//table//tbody//tr[1]//a[contains(@href,'edit_contact')]")
	    WebElement editButton;

	    @FindBy(xpath = "//input[@name='phone']")
	    WebElement phoneField;

	    @FindBy(xpath = "//input[@name='email']")
	    WebElement emailField;

	    @FindBy(xpath = "//textarea[@name='address']")
	    WebElement addressField;

	    @FindBy(xpath = "//textarea[@name='del_time']")
	    WebElement deliveryTimeField;

	    @FindBy(xpath = "//input[@name='del_limit']")
	    WebElement deliveryChargeField;

	    @FindBy(xpath = "//button[@name='Update']")
	    WebElement updateButton;

	    @FindBy(xpath = "//button[contains(text(),'Reset')]")
	    WebElement resetButton;

	    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
	    WebElement successAlert;

	    

	    public void clickManageContact() {
	        wait.until(ExpectedConditions.elementToBeClickable(manageContactTile)).click();
	    }

	    public void clickMoreInfo() {
	        wait.until(ExpectedConditions.elementToBeClickable(manageContactMoreInfoButton)).click();
	    }

	    public void clickEdit() {
	        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
	    }

	    public void enterContactDetails(String phone, String email, String address,
	                                    String time, String charge) {

	        wait.until(ExpectedConditions.visibilityOf(phoneField)).clear();
	        phoneField.sendKeys(phone);

	        emailField.clear();
	        emailField.sendKeys(email);

	        addressField.clear();
	        addressField.sendKeys(address);

	        deliveryTimeField.clear();
	        deliveryTimeField.sendKeys(time);

	        deliveryChargeField.clear();
	        deliveryChargeField.sendKeys(charge);
	    }

	    public void clickUpdate() {
	        wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
	        wait.until(ExpectedConditions.visibilityOf(successAlert));
	    }

	    public void clickReset() {
	        wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();
	    }

	    public String getSuccessMessage() {
	        return wait.until(ExpectedConditions.visibilityOf(successAlert)).getText();
	    }
	}

