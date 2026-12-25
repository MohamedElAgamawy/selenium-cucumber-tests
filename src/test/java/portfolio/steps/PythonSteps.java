package portfolio.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;
import portfolio.pages.InquiryPage;
import portfolio.pages.OrderCleanupPage;

/** Steps for the two demos that run Python in the browser. */
public class PythonSteps {
    private final Browser browser;
    private OrderCleanupPage orders;
    private InquiryPage inquiries;

    public PythonSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I am on the order cleanup page")
    public void openOrders() {
        orders = new OrderCleanupPage(browser.open(OrderCleanupPage.PATH));
    }

    @When("I clean the sample orders")
    public void cleanAll() {
        orders.cleanAll();
    }

    @Then("the counts are")
    public void counts(Map<String, String> expected) {
        assertEquals(orders.counts(), expected);
    }

    @Then("the Excel report is ready to download")
    public void report() {
        assertTrue(orders.reportIsReady());
    }

    @When("I clean an order with")
    public void cleanOne(Map<String, String> fields) {
        orders.cleanOne(fields);
    }

    @Then("the cleaned order says {string}")
    public void result(String text) {
        assertTrue(orders.result().contains(text), orders.result());
    }

    @Given("I am on the inquiry sorter page")
    public void openInquiries() {
        inquiries = new InquiryPage(browser.open(InquiryPage.PATH));
    }

    @When("{string} writes {string}")
    public void write(String name, String message) {
        inquiries.send(name, name.toLowerCase() + "@example.com", message);
    }

    @Then("the topic is {string}")
    public void topic(String topic) {
        assertEquals(inquiries.topic(), topic);
    }

    @Then("the draft reply mentions {string}")
    public void draft(String text) {
        assertTrue(inquiries.draft().contains(text), inquiries.draft());
    }

    @Then("a person must answer because of {string}")
    public void person(String reason) {
        assertEquals(inquiries.action(), "A person must answer this one. " + reason + ".");
        assertEquals(inquiries.draft(), "");
    }
}
