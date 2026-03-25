package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
	 WebDriver driver;

	
	    @FindBy(xpath = "//a[@class='nav-link' and @data-toggle='dropdown']")
	    WebElement adminDropdown;

	    // Logout button
	    @FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/logout']")
	    WebElement logoutButton;
	    
	    @FindBy(xpath = "//a[contains(@href,'list-news') and @class='small-box-footer']")
		WebElement manageNewsmoreInfo;
	    
	    
	    public LogoutPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    public ManageNewsPage clickOnManageNewsMoreInfo() {
	    	manageNewsmoreInfo.click();
			return new ManageNewsPage(driver) ;
	    	
	    }

	    public void logoutFromApplication() throws InterruptedException
	    {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    	wait.until(ExpectedConditions.elementToBeClickable(adminDropdown)).click();
	    	//adminDropdown.click(); 
	    	wait.until(ExpectedConditions.visibilityOf(logoutButton));
	    	Thread.sleep(2000); 
	    	wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
	    

	       // logoutButton.click();  
	    }
	    
	    


}
