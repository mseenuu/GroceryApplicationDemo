package testscript;



import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;

public class ManageContactTest extends Base {

    @Test(priority = 1, description = "Verify Contact Update")
    public void verifyContactUpdate() throws IOException {
    	
    	 String user = ExcelUtility.getStringData(1, 0, "loginpage").trim();
         String pass = ExcelUtility.getStringData(1, 1, "loginpage").trim();

         String url = properties.getProperty("url");
         String address = properties.getProperty("address");
         String email = properties.getProperty("email");
         String phone = properties.getProperty("phone");
         String time = properties.getProperty("time");
         String charge = properties.getProperty("charge");

        
         driver.get(url);

        LoginPage login = new LoginPage(driver);
        login.login(user, pass); 
        ManageContactPage contact = new ManageContactPage(driver);

        contact.clickManageContact();
        contact.clickMoreInfo();
        contact.clickEdit();

       

        contact.enterContactDetails(phone, email, address, time, charge);
        contact.clickUpdate();

        String actualMessage = contact.getSuccessMessage();
        Assert.assertTrue(actualMessage.contains("Updated Successfully"),
                "Update failed!");
    }

    @Test(priority = 2, description = "Verify Reset Functionality")
    public void verifyResetButton() throws IOException {
    	
    	 String user = ExcelUtility.getStringData(1, 0, "loginpage").trim();
         String pass = ExcelUtility.getStringData(1, 1, "loginpage").trim();

        LoginPage login = new LoginPage(driver);
        login.login(user, pass); 

        ManageContactPage contact = new ManageContactPage(driver);

        contact.clickManageContact();
        contact.clickMoreInfo();
        contact.clickEdit();

        contact.clickReset();

       
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("list"),
                "Reset did not navigate properly");
    }
}
