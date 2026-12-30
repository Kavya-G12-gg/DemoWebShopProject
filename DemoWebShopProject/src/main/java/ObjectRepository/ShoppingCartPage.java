
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.Utility;

public class ShoppingCartPage {

    WebDriver driver;
    Utility gu;

    public ShoppingCartPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        gu = new Utility(driver);
    }

    @FindBy(linkText = "Shopping cart")
    private WebElement shoppingCart;

    @FindBy(css = ".cart-item-row")
    private WebElement cartProduct;

    @FindBy(id = "termsofservice")
    private WebElement terms;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public void openShoppingCart() {

        gu.click(shoppingCart);
    }

    public boolean verifyProduct() {

        return gu.isDisplayed(cartProduct);
    }

    public void clickCheckout() {

        if (!terms.isSelected()) {
            gu.click(terms);
        }

        gu.click(checkoutButton);
    }
}
