package portfolio.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import portfolio.pages.CipherPage;

public class CipherSteps {
    private final Browser browser;
    private CipherPage page;

    public CipherSteps(Browser browser) {
        this.browser = browser;
    }
    private String message;

    @Given("I choose the {string} cipher")
    public void choose(String cipher) {
        page = new CipherPage(browser.open(CipherPage.PATH));
        page.choose(cipher);
    }

    @When("I encode {string}")
    public void encode(String text) {
        message = text;
        page.write(text);
    }

    @Then("decoding the result gives {string}")
    public void decode(String expected) {
        assertNotEquals(page.result(), message);
        page.switchToDecode();
        assertEquals(page.result().toUpperCase(), expected);
    }
}
