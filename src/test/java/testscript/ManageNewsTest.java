package testscript;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base {

	@Test
	public void clickMoreInfoButton() throws InterruptedException {

		try {

			String user = ExcelUtility.getStringData(1, 0, "loginpage").trim();
			String pass = ExcelUtility.getStringData(1, 1, "loginpage").trim();
			String newsText = ExcelUtility.getStringData(1, 2, "loginpage").trim();			

			LoginPage login = new LoginPage(driver);
			login.login(user, pass);

			// Wait for login
			Thread.sleep(2000);

			ManageNewsPage manageNewsPage = new ManageNewsPage(driver);
			manageNewsPage.manageNewsMoreInfo();

			Thread.sleep(2000);

			manageNewsPage.newButton();
			manageNewsPage.enterNewsText(newsText);
			manageNewsPage.clickSaveButton();

			Thread.sleep(2000);

			if (manageNewsPage.isAlertDisplayed()) {
				System.out.println("Alert displayed: " + manageNewsPage.getAlertText());
			} else {
				throw new AssertionError("News creation failed - Alert not displayed");
			}

		} catch (IOException e) {
			throw new RuntimeException("Excel file issue", e);

		}
	}
}
