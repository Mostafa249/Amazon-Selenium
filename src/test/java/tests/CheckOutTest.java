package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.VideoGamesPage;

public class CheckOutTest extends BaseTest {

    @Test(description = "Verify full checkout scenario with products below 15k")
    @Description("This test logs in, adds video games under 15k to the cart, proceeds to checkout, and verifies totals")
    @Epic("Checkout Flow")
    @Feature("Add Products and Checkout")
    @Story("User adds multiple products and completes checkout")
    @Severity(SeverityLevel.CRITICAL)
    public void fullCheckOutScenario() {

        VideoGamesPage videoGamesPage = new LoginPage(driver)
                .clickSignIn()
                .enterEmail("YOUR_EMAIL")
                .enterPassword("YOUR_PASSWORD")
                .openAllMenu()
                .selectVideoGames()
                .applyFilters()
                .sortHighToLow()
                .addProductsBelow15k();

        CartPage cartPage = videoGamesPage.goToCartPage();

        cartPage.verifyAllProductsAdded(videoGamesPage.getAddedProducts());

        double cartTotal = cartPage.getCartItemsTotal();

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        double checkoutTotal = checkoutPage.getTotalAmountDouble();

        Assert.assertEquals(
                checkoutTotal,
                cartTotal,
                0.01,
                "Cart total does NOT match checkout total!"
        );

        checkoutPage.selectCashPayment();
    }
}