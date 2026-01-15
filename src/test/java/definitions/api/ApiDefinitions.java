package definitions.api;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.annotations.Steps;
import steps.api.ApiSteps;

@Slf4j
public class ApiDefinitions {

    @Steps
    private ApiSteps apiSteps;

    @Given("The user wants to have all possible UrkStat dataflows")
    public void userWantsToHaveAllDataflows() {
        log.info("The user wants to have all possible UrkStat dataflows");
    }

    @When("The user requests all possible UrkStat dataflows")
    public void getAllDataflows() {
        log.info("getAllDataflows");
        apiSteps.getAllDataflows();
    }

    @Then("The response should contain dataflows")
    public void responseShouldContainDataflows() {
        log.info("responseShouldContainDataflows");
        apiSteps.responseShouldContainDataflows();
    }

}
