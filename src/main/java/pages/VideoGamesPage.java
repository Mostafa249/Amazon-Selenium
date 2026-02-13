package pages;

import org.openqa.selenium.*;

import java.util.ArrayList;
import java.util.List;

public class VideoGamesPage extends BasePage {

    private By freeShipping = By.xpath("//a[.//span[contains(text(),'Free Shipping')]]");
    private By newCondition = By.xpath("//span[contains(text(),'New')]");
    private By sortDropdown = By.id("s-result-sort-select");
    private By products = By.cssSelector(".s-main-slot .s-result-item");
    private By nextPage = By.cssSelector(".s-pagination-next");
    private By cartIcon = By.id("nav-cart"); // top right cart icon

    private List<String> addedProducts = new ArrayList<>(); // <-- declare here
    int cartQuantity = 0;

    public VideoGamesPage(WebDriver driver) {
        super(driver);
    }

    public VideoGamesPage applyFilters() {
        actions.click(freeShipping);
        actions.click(newCondition);
        return this;
    }

    public VideoGamesPage sortHighToLow() {
        actions.selectByVisibleText(sortDropdown, "Price: High to Low");
        return this;
    }

    public VideoGamesPage addProductsBelow15k() {
        addedProducts.clear();
        boolean reachedEnd = false;

        while (!reachedEnd) {
            boolean addedInThisPage = false;
            List<WebElement> items = actions.findElements(products);

            for (WebElement item : items) {
                try {
                    String priceText = item.findElement(By.cssSelector(".a-price-whole"))
                            .getText()
                            .replace(",", "")
                            .trim();
                    int price = Integer.parseInt(priceText);

                    if (price < 15000) {
                        String productName = item.findElement(By.cssSelector("h2 span")).getText();

                        // Click "Add to cart" button directly in the listing
                        WebElement addBtn = item.findElement(By.cssSelector("button[name='submit.addToCart']"));
                        addBtn.click();

                        addedProducts.add(productName);
                        addedInThisPage = true;

                        // Optional: wait a bit for cart to update
                        Thread.sleep(1000);
                    }
                } catch (Exception ignored) {}
            }

            // Check cart quantity from Amazon cart widget
            try {
                WebElement totalQtyElement = driver.findElement(By.id("ewc-total-quantity"));
                cartQuantity = Integer.parseInt(totalQtyElement.getAttribute("value"));
            } catch (Exception ignored) {}

            // Stop if any product was added in this page
            if (cartQuantity > 0 || addedInThisPage) {
                reachedEnd = true;
            }
            // Go to next page if no product added and next page exists
            else if (actions.isDisplayed(nextPage)) {
                actions.click(nextPage);
            } else {
                reachedEnd = true;
            }
        }
        System.out.println("Products added: " + cartQuantity);
        return this;
    }

    public int getAddedProducts() {
        return cartQuantity;
    }

    public CartPage goToCartPage() {
        actions.click(cartIcon);
        return new CartPage(driver);
    }
}
