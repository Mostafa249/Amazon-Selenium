package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private By cartItems = By.cssSelector("div.sc-list-item[data-itemtype='active']");
    private By proceedToCheckoutBtn = By.name("proceedToRetailCheckout");
    private By itemPrice = By.cssSelector(".sc-item-price-block span.a-offscreen");


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage verifyAllProductsAdded(int expectedCount) {
        int actual = actions.findElements(cartItems).size();
        if (actual != expectedCount) {
            throw new RuntimeException("Cart items mismatch! Expected: "
                    + expectedCount + ", Found: " + actual);
        }
        return this;
    }

    public CheckoutPage proceedToCheckout() {
        actions.click(proceedToCheckoutBtn);
        return new CheckoutPage(driver);
    }

    public double getCartItemsTotal() {

        double total = 0.0;

        List<WebElement> items = driver.findElements(
                cartItems
        );

        for (WebElement item : items) {

            List<WebElement> prices = item.findElements(
                    itemPrice
            );

            String validPrice = null;

            for (WebElement price : prices) {
                String text = price.getAttribute("textContent").trim();
                if (!text.isEmpty()) {
                    validPrice = text;
                    break; // take first non-empty price only
                }
            }

            if (validPrice == null) {
                throw new RuntimeException("No valid price found for cart item!");
            }

            validPrice = validPrice.replaceAll("[^0-9.]", "");

            total += Double.parseDouble(validPrice);
        }

        return total;
    }

}