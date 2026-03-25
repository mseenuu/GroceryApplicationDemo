package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageCategoryPage;
import utilities.ExcelUtility;
import constant.Constant;

public class ManageCategoryTest extends Base {

	ManageCategoryPage categoryPage;

	@Test(priority = 1, description = "Verify user is able to add new category with image upload")
	public void verifyUserIsAbleToAddCategory() throws Exception {

		String username = ExcelUtility.getStringDataFromFile(Constant.TESTDATAFILE, "loginpage", 1, 0);

		String password = ExcelUtility.getStringDataFromFile(Constant.TESTDATAFILE, "loginpage", 1, 1);

		String categoryName = "Vegetables";

		driver.get(properties.getProperty("url"));

		LoginPage login = new LoginPage(driver);
		login.login(username, password);

		categoryPage = new ManageCategoryPage(driver);

		categoryPage.clickManageCategoryMoreInfo().clickNew().enterCategory(categoryName).selectDiscountGroup()
				.uploadImage() // uses FileUploadUtilities
				.clickSave();

		Assert.assertTrue(categoryPage.isAlertDisplayed(), " Category creation failed");
	}
}