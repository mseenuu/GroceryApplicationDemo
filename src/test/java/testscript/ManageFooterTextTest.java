package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageFooterTextPage;
import utilities.ExcelUtility;

public class ManageFooterTextTest extends Base {

    @Test(description = "Verify Reset and Update functionality of Footer Text")
    public void verifyFooterTextUpdateAndReset() throws Exception {

        // 🔹 Test Data
        String user = ExcelUtility.getStringData(1, 0, "loginpage").trim();
        String pass = ExcelUtility.getStringData(1, 1, "loginpage").trim();

        String url = properties.getProperty("url");
        String address = properties.getProperty("address");
        String email = properties.getProperty("email");
        String phone = properties.getProperty("phone");

        // 🔹 Launch Application
        driver.get(url);

        // 🔹 Login
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);

        ManageFooterTextPage footer = new ManageFooterTextPage(driver);

        // ================= RESET FLOW =================
        footer.clickMoreInfoFooterText();
        footer.clickEditButton(1);
        footer.clickResetButton();

        // 🔹 Validate Reset
        Assert.assertTrue(
                driver.getCurrentUrl().contains("list-footertext"),
                "Reset navigation failed!"
        );

        // 🔥 IMPORTANT: Reinitialize page after navigation
        footer = new ManageFooterTextPage(driver);

        // ================= UPDATE FLOW =================
        // ❌ No need to click more info again

        footer.clickEditButton(1);
        footer.updateFooterText(address, email, phone);
        footer.clickUpdateButton();

        // 🔹 Validate Update
        String message = footer.getSuccessMessage();
        System.out.println("Update Message: " + message);

        Assert.assertTrue(
                message.contains("Footer Text Updated Successfully"),
                "Footer update failed!"
        );
    }
}