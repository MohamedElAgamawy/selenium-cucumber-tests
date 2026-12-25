package portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShopPage extends Page {
    public static final String PATH = "/demos/shop/";

    public ShopPage(WebDriver driver) {
        super(driver);
    }

    public void search(String text) {
        retype("[aria-label='Search the shop']", text);
    }

    public String results() {
        return find(".results").getText();
    }

    public void add(String product) {
        find("[aria-label='Add " + product + " to the bag']").click();
    }

    public void waitForMessage(String text) {
        waitForText(".toast", text);
    }

    public String bag() {
        return find(".bagbtn").getText().strip();
    }
}
