package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class DriverActions {

    private WebDriver driver;
    private WebDriverWait wait;

    public DriverActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Waits
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Basic Actions
    public void click(By locator) {
        WebElement element = waitForClickable(locator);

        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);
        }
    }

    public void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    public List<WebElement> findElements(By locator) {
        waitForVisibility(locator);
        return driver.findElements(locator);
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectByVisibleText(By locator, String text) {
        new Select(waitForVisibility(locator)).selectByVisibleText(text);
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void waitForAnimationToFinish(By locator) {
        wait.until(driver -> {
            WebElement element = driver.findElement(locator);
            String transform = element.getCssValue("transform");
            return transform == null || transform.equals("none");
        });
    }
}
