package portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GymPage extends Page {
    public static final String PATH = "/demos/gym/#classes";

    public GymPage(WebDriver driver) {
        super(driver);
    }

    public void book(String name, String gymClass) {
        find(".me input").sendKeys(name);
        driver.findElement(By.xpath("//article[.//b[.='" + gymClass + "']]//button")).click();
    }

    public void waitForAnswer(String text) {
        waitForText(".week em", text);
    }
}
