package portfolio.pages;

import java.util.stream.Collectors;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransportPage extends Page {
    public static final String PATH = "/demos/transport/";

    public TransportPage(WebDriver driver) {
        super(driver);
    }

    public void from(String place) {
        retype(".field:nth-of-type(1) input", place);
    }

    public void to(String place) {
        driver.findElements(By.cssSelector(".field input")).get(1).sendKeys(Keys.chord(Keys.CONTROL, "a"), place);
    }

    public void leaveOut(String kind) {
        clickButton(kind);
    }

    public int trips() {
        return driver.findElements(By.cssSelector(".trip")).size();
    }

    /** The lines of a trip in order, such as "M1, M3". Walking has no name. */
    public String lines(int trip) {
        return driver.findElements(By.cssSelector(".trip")).get(trip).findElements(By.cssSelector(".strip i")).stream()
                .map(line -> line.getText().strip()).filter(name -> !name.isEmpty()).collect(Collectors.joining(", "));
    }

    public String facts(int trip) {
        return driver.findElements(By.cssSelector(".trip .facts")).get(trip).getText();
    }

    public void waitForHint(String text) {
        waitForText(".none", text);
    }
}
