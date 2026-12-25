package portfolio.pages;

import org.openqa.selenium.WebDriver;

public class InquiryPage extends Page {
    public static final String PATH = "/demos/inquiry-sorter/";

    public InquiryPage(WebDriver driver) {
        super(driver);
    }

    public void send(String name, String email, String message) {
        type("input[name=name]", name);
        type("input[name=email]", email);
        type("textarea", message);
        clickButton("Sort this message");
        waitUntilTextIs("#msg", "");
    }

    public String topic() {
        return find("#topic").getText();
    }

    public String action() {
        return find("#action").getText();
    }

    public String draft() {
        return find("#draft").getText();
    }
}
