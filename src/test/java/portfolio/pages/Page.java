package portfolio.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Shared helpers. Pages wait for a condition and never sleep. */
abstract class Page {
    protected final WebDriver driver;

    Page(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement find(String css) {
        return driver.findElement(By.cssSelector(css));
    }

    protected void type(String css, String text) {
        var field = find(css);
        field.clear();
        field.sendKeys(text);
    }

    /** The Python demos download Python first, so they get more time. */
    protected void waitUntilTextIs(String css, String text) {
        new WebDriverWait(driver, Duration.ofSeconds(90)).until(ExpectedConditions.textToBe(By.cssSelector(css), text));
    }

    protected void waitUntilVisible(String css) {
        new WebDriverWait(driver, Duration.ofSeconds(90)).until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(css)));
    }

    protected void clickButton(String name) {
        driver.findElement(By.xpath("//button[normalize-space()='" + name + "']")).click();
    }
}
