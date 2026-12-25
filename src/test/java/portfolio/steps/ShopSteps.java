package portfolio.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.ShopPage;

public class ShopSteps {
    private final Browser browser;
    private ShopPage page;

    public ShopSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I am in the online shop")
    public void open() {
        page = new ShopPage(browser.open(ShopPage.PATH));
    }

    @When("I search the shop for {string}")
    public void search(String text) {
        page.search(text);
    }

    @Then("the shop shows {string}")
    public void shows(String product) {
        assertTrue(page.results().contains(product), page.results());
    }

    @When("I put {string} in the bag {int} times")
    public void add(String product, int times) {
        for (int i = 0; i < times; i++) page.add(product);
    }

    @Then("the shop tells me {string}")
    public void tellsMe(String text) {
        page.waitForMessage(text);
    }

    @Then("the bag has {int} items")
    public void bagHas(int items) {
        assertEquals(page.bag(), String.valueOf(items));
    }
}
