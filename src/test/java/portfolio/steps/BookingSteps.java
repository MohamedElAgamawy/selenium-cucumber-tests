package portfolio.steps;

import static org.testng.Assert.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import portfolio.pages.BookingPage;

public class BookingSteps {
    private final Browser browser;
    private BookingPage page;

    public BookingSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("I am on the bike repair page")
    public void open() {
        page = new BookingPage(browser.open(BookingPage.PATH));
    }

    @When("I choose {string}")
    public void choose(String part) {
        page.choosePart(part);
    }

    @Then("the price is {string}")
    public void price(String price) {
        assertEquals(page.price(), price);
    }

    @Then("the booking form shows {string}")
    public void form(String repair) {
        assertEquals(page.repair(), repair);
        assertEquals(page.repairInForm(), repair);
    }

    @When("I book as {string} with phone {string} for {word}")
    public void book(String name, String phone, String day) {
        var today = LocalDate.now();
        page.book(name, phone, day.equals("yesterday") ? today.minusDays(1) : day.equals("tomorrow") ? today.plusDays(1) : today);
    }

    @Then("I see {string}")
    public void message(String text) {
        assertEquals(page.message(), text);
    }
}
