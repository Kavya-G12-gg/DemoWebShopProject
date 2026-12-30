
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.Utility;

public class ProductPage {

    WebDriver driver;
    Utility gu;

    public ProductPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        gu = new Utility(driver);
    }

    @FindBy(css = "input[value='Add to cart']")
    private WebElement addToCartButton;

    @FindBy(css = ".bar-notification")
    private WebElement notification;

    public void addProductToCart() {

        gu.click(addToCartButton);
    }

    public String getNotification() {

        return gu.getText(notification);
    }
}
