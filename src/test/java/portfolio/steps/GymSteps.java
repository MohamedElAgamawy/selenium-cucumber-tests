package portfolio.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.GymPage;

public class GymSteps {
    private final Browser browser;
    private GymPage page;

    public GymSteps(Browser browser) {
        this.browser = browser;
    }

    @When("{string} books the class {string}")
    public void book(String name, String gymClass) {
        page = new GymPage(browser.open(GymPage.PATH));
        page.book(name, gymClass);
    }

    @Then("the gym says {string}")
    public void gymSays(String text) {
        page.waitForAnswer(text);
    }
}
