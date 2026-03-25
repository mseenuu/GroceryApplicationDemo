package utilities;

import org.openqa.selenium.WebElement;

public class FileUploadUtilities {

    public void sendKeys(WebElement element, String path) {
        element.sendKeys(path);
    }
}