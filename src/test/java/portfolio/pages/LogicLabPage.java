package portfolio.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogicLabPage extends Page {
    public static final String PATH = "/demos/logic-lab/";

    public LogicLabPage(WebDriver driver) {
        super(driver);
    }

    public void open(String example) {
        clickButton(example);
    }

    public void switchOn(String input) {
        find(".gate[aria-label='" + input + ", 0']").click();
    }

    public void switchOff(String input) {
        find(".gate[aria-label='" + input + ", 1']").click();
    }

    public String output(String name) {
        return find(".gate[aria-label^='" + name + ",']").getDomAttribute("aria-label").replaceAll(".*, ", "");
    }

    public List<List<String>> truthTable() {
        return driver.findElements(By.cssSelector("#table tr")).stream()
                .map(row -> row.findElements(By.cssSelector("th, td")).stream().map(WebElement::getText).toList()).toList();
    }
}
