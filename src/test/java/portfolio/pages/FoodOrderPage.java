package portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FoodOrderPage extends Page {
    public static final String PATH = "/demos/food-order/";

    public FoodOrderPage(WebDriver driver) {
        super(driver);
    }

    public void startAgain() {
        clickButton("Start again");
    }

    public void add(String dish) {
        driver.findElement(By.cssSelector("button[aria-label='Add one " + dish + "']")).click();
    }

    public void orderAs(String customer) {
        find("input[value='" + customer + "']").click();
    }

    public String toPay() {
        return find("#pay").getText();
    }

    public String order() {
        return find("#lines").getText();
    }
}
