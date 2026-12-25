package portfolio.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.FableSearchPage;

public class FableSearchSteps {
    private final Browser browser;
    private FableSearchPage page;

    public FableSearchSteps(Browser browser) {
        this.browser = browser;
    }

    @When("I search the fables for {string}")
    public void search(String text) {
        page = new FableSearchPage(browser.open(FableSearchPage.PATH));
        page.search(text);
    }

    @Then("the first fable is {string}")
    public void firstFable(String title) {
        page.waitForFirst(title);
    }

    @Then("I am asked {string}")
    public void asked(String text) {
        page.waitForSuggestion(text);
    }
}
