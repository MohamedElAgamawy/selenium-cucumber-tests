package portfolio.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.MetroPage;

public class MetroSteps {
    private final Browser browser;
    private MetroPage page;

    public MetroSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I am on the metro page")
    public void open() {
        page = new MetroPage(browser.open(MetroPage.PATH));
    }

    @When("I search from {string} to {string}")
    public void search(String from, String to) {
        page.search(from, to);
    }

    @Then("the trip takes {string}")
    public void trip(String summary) {
        assertEquals(page.summary(), summary);
    }

    @Then("I am told {string}")
    public void told(String step) {
        assertTrue(page.steps().contains(step), page.steps().toString());
    }
}
