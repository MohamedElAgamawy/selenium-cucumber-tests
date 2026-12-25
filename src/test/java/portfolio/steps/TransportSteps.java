package portfolio.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.TransportPage;

public class TransportSteps {
    private final Browser browser;
    private TransportPage page;

    public TransportSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I plan a trip from {string} to {string}")
    public void plan(String from, String to) {
        page = new TransportPage(browser.open(TransportPage.PATH));
        page.from(from);
        page.to(to);
    }

    @When("I leave out the {string}")
    public void leaveOut(String kind) {
        page.leaveOut(kind);
    }

    @When("I change the destination to {string}")
    public void changeDestination(String to) {
        page.to(to);
    }

    @Then("the first trip uses {string}")
    public void firstTripUses(String lines) {
        assertEquals(page.lines(0), lines);
    }

    @Then("the first trip has {string}")
    public void firstTripHas(String fact) {
        assertTrue(page.facts(0).contains(fact), page.facts(0));
    }

    @Then("no trip uses {string}")
    public void noTripUses(String line) {
        for (int trip = 0; trip < page.trips(); trip++) assertFalse(page.lines(trip).contains(line), page.lines(trip));
    }

    @Then("there is at least one trip")
    public void atLeastOneTrip() {
        assertTrue(page.trips() > 0);
    }

    @Then("I am asked to choose two different places")
    public void askedForTwoPlaces() {
        page.waitForHint("Those are the same place. Choose two different ones.");
    }
}
