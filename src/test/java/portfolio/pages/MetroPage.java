package portfolio.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MetroPage extends Page {
    public static final String PATH = "/demos/metro/";

    public MetroPage(WebDriver driver) {
        super(driver);
    }

    public void search(String from, String to) {
        type("#from", from);
        type("#to", to);
        clickButton("Find the route");
    }

    public String summary() {
        return find("#sum").getText();
    }

    public List<String> steps() {
        return driver.findElements(By.cssSelector(".leg h3, .leg p")).stream().map(WebElement::getText).toList();
    }
}
