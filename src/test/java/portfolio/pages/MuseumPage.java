package portfolio.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MuseumPage extends Page {
    public static final String PATH = "/demos/museum/";

    public MuseumPage(WebDriver driver) {
        super(driver);
    }

    /** Sells a ticket for the first event and returns its number. */
    public String sellTo(String visitor) {
        clickButton("Tickets");
        find("input[name=name]").sendKeys(visitor);
        find(".counter .main").click();
        String number = find(".stub b").getText();
        find("[aria-label=Close]").click();
        return number;
    }

    public void check(String ticket) {
        clickButton("Door");
        find("input[name=id]").sendKeys(Keys.chord(Keys.CONTROL, "a"), ticket);
        clickButton("Let in");
    }

    public void waitForAnswer(String text) {
        waitForText(".answer", text);
    }
}
