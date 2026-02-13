package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.awt.*;

public class CheckoutPage extends BasePage {

    private By addAddressBtn = By.id("ship-to-this-address");
    private By cashPaymentOption = By.xpath("//span[contains(text(),'Cash on Delivery')]");
    private By totalAmount =By.xpath(
            "//div[contains(@class,'order-summary-line-term')][span[text()='Order total']]" +
                    "/following-sibling::div[contains(@class,'order-summary-line-definition')]"
    );
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage addAddress() {
        actions.click(addAddressBtn);
        return this;
    }

    public CheckoutPage selectCashPayment() {
        actions.click(cashPaymentOption);
        return this;
    }


    public double getTotalAmountDouble() {
        String totalText = actions.getText(totalAmount);
        System.out.println("The total text: " + totalText);

        if (totalText == null || totalText.trim().isEmpty()) {
            throw new RuntimeException("Checkout total is empty!");
        }

        totalText = totalText.replaceAll("[^0-9.]", "");

        return Double.parseDouble(totalText);
    }
}
