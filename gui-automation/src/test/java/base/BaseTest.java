package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import utils.ConfigReader;
import utils.DriverManager;

public class BaseTest {

    public WebDriver driver;
    public HomePage homePage;

    @BeforeMethod
    public void setUp() {
        DriverManager.init(ConfigReader.get("browser"));
        driver = DriverManager.get();
        driver.get(ConfigReader.get("base.url"));
        homePage = new HomePage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quit();
    }
}
