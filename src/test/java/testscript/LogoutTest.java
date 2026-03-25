package testscript;

import org.testng.annotations.Test;

import pages.LoginPage;
import pages.LogoutPage;
import utilities.ExcelUtility;

public class LogoutTest extends Base {

	@Test
	public void verifyLogout() {

		try {
			// Login first
			String user = ExcelUtility.getStringData(1, 0, "loginpage").trim();
			String pass = ExcelUtility.getStringData(1, 1, "loginpage").trim();

			LoginPage login = new LoginPage(driver);
			login.login(user, pass);

			Thread.sleep(3000);

			LogoutPage logout = new LogoutPage(driver);

			logout.logoutFromApplication();

			// Validate logout
//	            if (!logout.isLogoutSuccessful()) {
//	                throw new AssertionError("Logout failed");
//	            }

		} catch (Exception e) {
			throw new RuntimeException("Test failed", e);
		}
	}
}
