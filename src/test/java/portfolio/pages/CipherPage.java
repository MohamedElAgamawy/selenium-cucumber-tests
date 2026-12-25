package portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CipherPage extends Page {
    public static final String PATH = "/demos/ciphers/";

    public CipherPage(WebDriver driver) {
        super(driver);
    }

    public void choose(String cipher) {
        driver.findElement(By.xpath("//nav//button[starts-with(normalize-space(),'" + cipher + "')]")).click();
    }

    public void write(String message) {
        retype("textarea", message);
    }

    public String result() {
        return find(".result output").getText();
    }

    public void switchToDecode() {
        clickButton("Switch to decode");
    }
}
