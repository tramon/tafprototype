package steps;

import net.serenitybdd.annotations.Step;
import net.thucydides.core.steps.ScenarioSteps;
import org.fluentlenium.core.annotation.Page;
import org.hamcrest.MatcherAssert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.SearchResultsPage;

import java.time.Duration;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class SearchResultsSteps extends ScenarioSteps {

    @Page
    private SearchResultsPage searchResultsPage;

    @Step
    public void searchResultsPageShouldBeOpen() {
        searchResultsPage.withTimeoutOf(Duration.ofSeconds(10))
                .waitFor(ExpectedConditions.visibilityOf(searchResultsPage.getPlaceholder()));
    }

    @Step
    public void placeholderShouldContain(String expectedSearchQuery) {
        MatcherAssert.assertThat(
                "Search results placeholder should contain",
                searchResultsPage.getPlaceholder().getValue(), containsString(expectedSearchQuery));
    }

}
