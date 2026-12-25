package portfolio.pages;

import java.util.LinkedHashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderCleanupPage extends Page {
    public static final String PATH = "/demos/order-cleanup/";

    public OrderCleanupPage(WebDriver driver) {
        super(driver);
    }

    public void cleanAll() {
        clickButton("Clean the 315 orders");
        waitUntilVisible("#counts");
    }

    public Map<String, String> counts() {
        var counts = new LinkedHashMap<String, String>();
        driver.findElements(By.cssSelector("#counts div"))
                .forEach(c -> counts.put(c.findElement(By.tagName("dt")).getText(), c.findElement(By.tagName("dd")).getText()));
        return counts;
    }

    public boolean reportIsReady() {
        var link = find("#get");
        return link.isDisplayed() && link.getDomProperty("href").startsWith("blob:");
    }

    public void cleanOne(Map<String, String> fields) {
        fields.forEach((name, value) -> type("#one input[name='" + name + "']", value));
        clickButton("Clean this order");
        waitUntilTextIs("#msg", "");
    }

    public String result() {
        return find("#out").getText();
    }
}
