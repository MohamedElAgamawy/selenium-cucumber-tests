package portfolio.pages;

import java.time.LocalDate;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class BookingPage extends Page {
    public static final String PATH = "/demos/bike-repair/";

    public BookingPage(WebDriver driver) {
        super(driver);
    }

    public void choosePart(String part) {
        clickButton(part);
    }

    public String repair() {
        return find("#qn").getText();
    }

    public String price() {
        return find("#qp").getText();
    }

    public String repairInForm() {
        return find("select[name=repair] option:checked").getText();
    }

    public void book(String name, String phone, LocalDate day) {
        type("input[name=name]", name);
        type("input[name=phone]", phone);
        // Date fields expect a different typing order in each language, so the value is set directly.
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]", find("input[name=day]"), day.toString());
        clickButton("Book visit");
    }

    public String message() {
        return find("#msg").getText();
    }
}
