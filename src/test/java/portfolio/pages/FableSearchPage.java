package portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FableSearchPage extends Page {
    public static final String PATH = "/demos/search/";

    public FableSearchPage(WebDriver driver) {
        super(driver);
    }

    public void search(String text) {
        retype("input[type=search]", text);
    }

    public void waitForFirst(String title) {
        waitForText(".results li h2", title);
    }

    public void waitForSuggestion(String text) {
        waitForText(".typo", text);
    }
}
