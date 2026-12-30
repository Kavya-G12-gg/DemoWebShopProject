
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.Utility;

public class HomePage {

    WebDriver driver;
    Utility gu;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        gu = new Utility(driver);
    }

    @FindBy(id = "small-searchterms")
    private WebElement searchBox;

    @FindBy(xpath = "//input[@value='Search']")
    private WebElement searchButton;

    @FindBy(linkText = "14.1-inch Laptop")
    private WebElement laptop;

    public void searchProduct(String productName) {

        gu.sendKeys(searchBox, productName);
        gu.click(searchButton);
    }

    public void selectProduct() {

        gu.click(laptop);
    }
}
