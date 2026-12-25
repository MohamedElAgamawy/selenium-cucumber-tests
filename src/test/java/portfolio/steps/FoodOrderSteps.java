package portfolio.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import portfolio.pages.FoodOrderPage;

public class FoodOrderSteps {
    private final Browser browser;
    private FoodOrderPage page;

    public FoodOrderSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I start a new catering order as a {word}")
    public void open(String customer) {
        page = new FoodOrderPage(browser.open(FoodOrderPage.PATH));
        page.startAgain();
        page.orderAs(customer);
    }

    @When("I add")
    public void add(List<String> dishes) {
        dishes.forEach(page::add);
    }

    @Then("I pay {string}")
    public void pay(String amount) {
        assertEquals(page.toPay(), amount);
    }

    @Then("the order includes a free {string}")
    public void free(String dish) {
        assertTrue(page.order().contains(dish + "\nFree"), page.order());
    }
}
