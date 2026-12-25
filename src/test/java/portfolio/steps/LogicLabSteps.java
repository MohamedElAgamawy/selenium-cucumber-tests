package portfolio.steps;

import static org.testng.Assert.assertEquals;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.LogicLabPage;

public class LogicLabSteps {
    private final Browser browser;
    private LogicLabPage page;

    public LogicLabSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("the logic lab shows the {string} example")
    public void open(String example) {
        page = new LogicLabPage(browser.open(LogicLabPage.PATH));
        page.open(example);
    }

    @When("I switch on {string}")
    public void switchOn(String input) {
        page.switchOn(input);
    }

    @When("I switch off {string}")
    public void switchOff(String input) {
        page.switchOff(input);
    }

    @Then("{string} is {int}")
    public void output(String name, int value) {
        assertEquals(page.output(name), String.valueOf(value));
    }

    @Then("the truth table is")
    public void truthTable(DataTable expected) {
        assertEquals(page.truthTable(), expected.asLists());
    }
}
