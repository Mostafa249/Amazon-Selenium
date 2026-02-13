package pages;

import org.openqa.selenium.WebDriver;
import utils.DriverActions;

public class BasePage {

    protected WebDriver driver;
    protected DriverActions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new DriverActions(driver);
    }
}
