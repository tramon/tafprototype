package definitions.ukrstat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.annotations.Steps;
import steps.common.CommonSteps;
import steps.HomePageSteps;

@Slf4j
public class HomePageDefinitions {

    @Steps
    private HomePageSteps homePageSteps;

    @Steps
    private CommonSteps commonSteps;

    @Given("^The user opens an UkrStat page$")
    public void openLoginPage() {
        commonSteps.openBrowser();
        commonSteps.navigateToBaseUrl();
        homePageSteps.waitForPageLoading();
    }

    @When("The user gives consent to the use of all cookies")
    public void consentCookies() {
        homePageSteps.consentCookies();
    }

    @When("The user types {string} in the main search field")
    public void simpleSearchFor(String searchQuery) {
        homePageSteps.simpleSearchFor(searchQuery);
    }

}
