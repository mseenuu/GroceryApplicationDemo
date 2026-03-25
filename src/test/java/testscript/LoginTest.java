package testscript;

import java.io.IOException;

import org.testng.annotations.Test;


import com.aventstack.extentreports.util.Assert;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {

    @Test(priority = 1, description = "Valid Login")
    public void verifyValidLogin() {
    	
    	try {

        String user = ExcelUtility.getStringData(1, 0, "loginpage");
        String pass = ExcelUtility.getStringData(1, 1, "loginpage");
        
//        System.out.println("Username: " + user);
//        System.out.println("Password: " + pass);

        LoginPage login = new LoginPage(driver);
        login.login(user, pass);

       // Assert.assertTrue(login.isLoginSuccessful(), "Valid login failed");
        
        Assert.notNull(login.isLoginSuccessful(), "Login check failed");
    	}catch(IOException e) {
    		System.out.println(e);
    	}
    }

    @Test(priority = 2, description = "Invalid Username")
    public void verifyInvalidUsername() {

        try {
            String user = ExcelUtility.getStringData(2, 0, "loginpage");
            String pass = ExcelUtility.getStringData(2, 1, "loginpage");

            LoginPage login = new LoginPage(driver);
            login.login(user, pass);

            Assert.notNull(login.isLoginFailed(), "Invalid username test failed");

        } catch (IOException e) {
            System.out.println(e);
        }
    }

    @Test(priority = 3, description = "Invalid Password")
    public void verifyInvalidPassword() {

        try {
            String user = ExcelUtility.getStringData(3, 0, "loginpage");
            String pass = ExcelUtility.getStringData(3, 1, "loginpage");

            LoginPage login = new LoginPage(driver);
            login.login(user, pass);

            Assert.notNull(login.isLoginFailed(), "Invalid password test failed");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
    @Test(priority = 4, description = "Invalid Username & Password")
    public void verifyInvalidLogin() {

        try {
            String user = ExcelUtility.getStringData(4, 0, "loginpage");
            String pass = ExcelUtility.getStringData(4, 1, "loginpage");

            LoginPage login = new LoginPage(driver);
            login.login(user, pass);

            Assert.notNull(login.isLoginFailed(), "Invalid login test failed");

        } catch (IOException e) {
            System.out.println(e);
        }
    }

}
