package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage extends BasePage {

    private final By fileInput = By.id("file-upload");
    private final By submitButton = By.id("file-submit");
    private final By uploadedFileName = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    public FileUploadPage selectFile(String absolutePath) {
        driver.findElement(fileInput).sendKeys(absolutePath);
        return this;
    }

    public FileUploadPage submit() {
        click(submitButton);
        return this;
    }

    public String getUploadedFileName() {
        return waitForVisible(uploadedFileName).getText();
    }
}
