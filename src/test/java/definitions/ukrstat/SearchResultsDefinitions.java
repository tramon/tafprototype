package definitions.ukrstat;

import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Steps;
import steps.SearchResultsSteps;

public class SearchResultsDefinitions {

    @Steps
    private SearchResultsSteps searchResultsSteps;

    @Then("The user is on the search results page")
    public void searchResultsPageShouldBeOpen() {
        searchResultsSteps.searchResultsPageShouldBeOpen();
    }

    @Then("The search results placeholder should contain {string} query")
    public void placeholderShouldContain(String expectedSearchQuery) {
        searchResultsSteps.placeholderShouldContain(expectedSearchQuery);
    }

}
