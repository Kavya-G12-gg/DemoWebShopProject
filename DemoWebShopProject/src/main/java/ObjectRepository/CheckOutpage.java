package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import GenericUtility.Utility;

public class CheckOutpage {

    WebDriver driver;
    Utility gu;

    public CheckOutpage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        gu = new Utility(driver);
    }

    // Guest Checkout
    @FindBy(xpath = "//input[@value='Checkout as Guest']")
    private WebElement guestCheckout;

    // Billing Details
    @FindBy(id = "BillingNewAddress_FirstName")
    private WebElement firstName;

    @FindBy(id = "BillingNewAddress_LastName")
    private WebElement lastName;

    @FindBy(id = "BillingNewAddress_Email")
    private WebElement email;

    @FindBy(id = "BillingNewAddress_Company")
    private WebElement company;

    @FindBy(id = "BillingNewAddress_CountryId")
    private WebElement country;

    @FindBy(id = "BillingNewAddress_StateProvinceId")
    private WebElement state;

    @FindBy(id = "BillingNewAddress_City")
    private WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    private WebElement address;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    private WebElement zipcode;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    private WebElement phone;

    // Billing Continue
    @FindBy(css = "#billing-buttons-container input.button-1")
    private WebElement billingContinue;

    // Shipping Address Continue
    @FindBy(css = "#shipping-buttons-container input.button-1")
    private WebElement shippingAddressContinue;

    // Shipping Method Continue
    @FindBy(css = "#shipping-method-buttons-container input.button-1")
    private WebElement shippingMethodContinue;

    // Payment Method Continue
    @FindBy(css = "#payment-method-buttons-container input.button-1")
    private WebElement paymentMethodContinue;

    // Payment Information Continue
    @FindBy(css = "#payment-info-buttons-container input.button-1")
    private WebElement paymentInfoContinue;

    // Confirm Order
    @FindBy(css = "#confirm-order-buttons-container input.button-1")
    private WebElement confirmOrder;

    // Order Confirmation
    @FindBy(css = ".order-completed .title")
    private WebElement successMessage;


    // Guest Checkout
    public void guestCheckout() {

        gu.click(guestCheckout);
    }


    // Billing Details
    public void enterBillingDetails() {

        gu.sendKeys(firstName, "Kavya");
        gu.sendKeys(lastName, "tester");
        gu.sendKeys(email, "kavya123@example.com");
        gu.sendKeys(company, "TEKPYRAMKID");

        gu.selectDropdown(country, "United States");

        // State options load after country selection
        gu.selectDropdown(state, "Alabama");

        gu.sendKeys(city, "Birmingham");
        gu.sendKeys(address, "123 kengeri");
        gu.sendKeys(zipcode, "560060");
        gu.sendKeys(phone, "8073271787");
    }


    // Billing Continue
    public void billingContinue() {

        gu.click(billingContinue);
    }


    // Shipping Address Continue
    public void shippingAddressContinue() {

        gu.click(shippingAddressContinue);
    }


    // Shipping Method Continue
    public void shippingMethodContinue() {

        gu.click(shippingMethodContinue);
    }


    // Payment Method Continue
    public void paymentMethodContinue() {

        gu.click(paymentMethodContinue);
    }


    // Payment Information Continue
    public void paymentInfoContinue() {

        gu.click(paymentInfoContinue);
    }


    // Confirm Order
    public void confirmOrder() {

        gu.click(confirmOrder);
    }


    // Get Order Confirmation
    public String getSuccessMessage() {

        return gu.getText(successMessage);
    }
}