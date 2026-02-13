package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By allMenu = By.id("nav-hamburger-menu");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public MenuPage openAllMenu() {
        actions.click(allMenu);
        return new MenuPage(driver);
    }
}
