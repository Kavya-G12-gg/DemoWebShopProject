
package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepository.HomePage;
import ObjectRepository.ProductPage;
import ObjectRepository.ShoppingCartPage;
import ObjectRepository.CheckOutpage;

public class PurchaseProductTest extends BaseClass {

    @Test
    public void verifyProductPurchase() {

        // Step 1: Search Product

        HomePage hp = new HomePage(driver);

        hp.searchProduct("14.1-inch Laptop");

        hp.selectProduct();

        System.out.println("Product selected successfully");


        // Step 2: Add Product to Cart

        ProductPage pp = new ProductPage(driver);

        pp.addProductToCart();

        Assert.assertTrue(
            pp.getNotification().contains(
                "The product has been added"
            ),
            "Product was not added to cart"
        );

        System.out.println("Product added to cart");


        // Step 3: Open Shopping Cart

        ShoppingCartPage scp =
            new ShoppingCartPage(driver);

        scp.openShoppingCart();


        // Step 4: Verify Product in Cart

        Assert.assertTrue(
            scp.verifyProduct(),
            "Product not found in shopping cart"
        );

        System.out.println("Product verified in cart");


        // Step 5: Click Checkout

        scp.clickCheckout();


        // Step 6: Guest Checkout

        CheckOutpage cp = new CheckOutpage(driver);

        cp.guestCheckout();


        // Step 7: Enter Billing Details

        cp.enterBillingDetails();


        // Step 8: Billing Continue

        cp.billingContinue();


        // Step 9: Shipping Address Continue

        cp.shippingAddressContinue();


        // Step 10: Shipping Method

        cp.shippingMethodContinue();


        // Step 11: Payment Method

        cp.paymentMethodContinue();


        // Step 12: Payment Information

        cp.paymentInfoContinue();


        // Step 13: Confirm Order

        cp.confirmOrder();


        // Step 14: Verify Order Confirmation

        Assert.assertTrue(
            cp.getSuccessMessage().contains(
                "Your order has been successfully processed"
            ),
            "Order purchase failed"
        );

        System.out.println(
            "Order placed successfully!"
        );
    }
}
