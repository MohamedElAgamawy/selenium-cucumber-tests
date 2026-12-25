package portfolio.steps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/** Gives each scenario its own browser. A failed scenario gets a screenshot in the report. */
public class Browser {
    private ChromeDriver driver;

    public WebDriver open(String path) {
        if (driver == null) {
            var options = new ChromeOptions().addArguments("--window-size=1280,900", "--force-prefers-reduced-motion");
            if (Boolean.parseBoolean(System.getProperty("headless", "true"))) options.addArguments("--headless=new");
            driver = new ChromeDriver(options);
        }
        driver.get(System.getProperty("base.url", "https://mohamedelagamawy.github.io") + path);
        return driver;
    }

    @After
    public void close(Scenario scenario) {
        if (driver == null) return;
        try {
            if (scenario.isFailed()) scenario.attach(driver.getScreenshotAs(OutputType.BYTES), "image/png", "Page when it failed");
        } finally {
            driver.quit();
        }
    }
}
