# Browser tests with Java, Selenium and Cucumber

44 scenarios that open [my portfolio projects](https://mohamedelagamawy.github.io) in Chrome and use them like a visitor would. [See the latest report](https://mohamedelagamawy.github.io/demos/test-report/).

```gherkin
Scenario: A new ticket opens the door once
  When I sell a ticket to "Nadia Sample"
  And I check that ticket at the door
  Then the door says "Nadia Sample can go in"
  When I check that ticket at the door
  Then the door says "has already been used"
```

## Run the tests

You need Java 21, Maven and Chrome. Selenium downloads the matching driver.

```
mvn test
```

The report is saved to `target/report/index.html`. A failed scenario includes a screenshot.

- To watch the browser: `mvn test -Dheadless=false`
- To test another copy of the site: `mvn test -Dbase.url=http://localhost:8000`

## How it's organized

- `src/test/resources/features`: the scenarios, in plain English
- `src/test/java/portfolio/steps`: what each step does
- `src/test/java/portfolio/pages`: one class for each page, so a change to a page is fixed in one place

Up to four scenarios run at the same time, each in its own browser. Pages wait for a condition and never for a fixed time.

Made with AI assistance.
