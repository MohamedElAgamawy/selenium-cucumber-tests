package portfolio;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

/** Runs every feature file and writes the report to target/report/index.html. */
@CucumberOptions(features = "classpath:features", glue = "portfolio.steps",
        plugin = {"pretty", "timeline:target/timeline", "html:target/report/index.html"})
public class RunCucumberTest extends AbstractTestNGCucumberTests {

    /** Runs up to four scenarios at the same time, each in its own browser. */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios(ITestContext context) {
        return super.scenarios(context);
    }
}
