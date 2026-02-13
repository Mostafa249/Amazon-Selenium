package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MenuPage extends BasePage {

    private By seeAll = By.linkText("See all");
    private By videoGames = By.linkText("Video Games");

    public MenuPage(WebDriver driver) {
        super(driver);
    }

    public VideoGamesPage selectVideoGames() {
        actions.click(seeAll);
        actions.click(videoGames);
//        Commented this as amazon took me directly to all video games screen
//        actions.click(By.linkText("All Video Games"));
        return new VideoGamesPage(driver);
    }
}
