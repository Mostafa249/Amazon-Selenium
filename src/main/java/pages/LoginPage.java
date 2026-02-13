package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    private By signInBtn = By.id("nav-link-accountList");
    private By email = By.id("ap_email_login");
    private By continueBtn = By.id("continue");
    private By password = By.id("ap_password");
    private By submit = By.id("signInSubmit");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage clickSignIn() {
        actions.click(signInBtn);
        return this;
    }

    public LoginPage enterEmail(String user) {
        actions.type(email, user);
        actions.click(continueBtn);
        return this;
    }

    public HomePage enterPassword(String pass) {
        actions.type(password, pass);
        actions.click(submit);
        return new HomePage(driver);
    }
}
