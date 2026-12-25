package portfolio.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.MuseumPage;

public class MuseumSteps {
    private final Browser browser;
    private MuseumPage page;

    public MuseumSteps(Browser browser) {
        this.browser = browser;
    }
    private String ticket;

    @Given("I am at the museum desk")
    public void open() {
        page = new MuseumPage(browser.open(MuseumPage.PATH));
    }

    @When("I sell a ticket to {string}")
    public void sell(String visitor) {
        ticket = page.sellTo(visitor);
    }

    @When("I check that ticket at the door")
    public void checkSoldTicket() {
        page.check(ticket);
    }

    @When("I check ticket {string} at the door")
    public void check(String number) {
        page.check(number);
    }

    @Then("the door says {string}")
    public void doorSays(String text) {
        page.waitForAnswer(text);
    }
}
