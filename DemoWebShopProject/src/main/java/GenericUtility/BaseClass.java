
package GenericUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseClass {

    public WebDriver driver;

    @BeforeMethod
    public void launchApplication() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
            "https://demowebshop.tricentis.com/"
        );

        System.out.println("Application launched");
    }

    @AfterMethod
    public void closeApplication() {

        if (driver != null) {
            driver.quit();
        }
    }
}
