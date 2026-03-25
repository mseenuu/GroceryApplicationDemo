package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.AdminUserPage;

import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;

public class AdminUserTest extends Base {

	// public LogoutPage homepage;
	public AdminUserPage adminpage;

	@Test(priority = 1, groups = { "regression" }, description = "TestCase to Add new users")
	public void verifyTheUserIsAbleToCreateAdminUserDetails() throws IOException {

		String filePath = Constant.ADMINUSERTESTDATA;

		// Login Data
		String user = ExcelUtility.getStringData(1, 0, "loginpage");
		String pass = ExcelUtility.getStringData(1, 1, "loginpage");

		String userName = ExcelUtility.getStringDataFromFile(filePath, "adminpage", 1, 0);
		String confirmUserName = ExcelUtility.getStringDataFromFile(filePath, "adminpage", 1, 1);
		String userType = ExcelUtility.getStringDataFromFile(filePath, "adminpage", 1, 2);

		String url = properties.getProperty("url");

		driver.get(url);

		LoginPage login = new LoginPage(driver);
		login.login(user, pass);

		adminpage = new AdminUserPage(driver);

		adminpage.clickAdminMoreInfo();
		adminpage.clickNewButton();
		adminpage.enterUsername(userName);
		adminpage.enterPassword(confirmUserName);
		adminpage.selectUserType(userType);
		adminpage.clickSaveButton();

		Assert.assertTrue(adminpage.isAlertDisplayed(), "Admin user creation failed");
	}
}
