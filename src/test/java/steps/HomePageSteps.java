package steps;

import net.serenitybdd.annotations.Step;
import net.thucydides.core.steps.ScenarioSteps;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.HomePage;

import java.time.Duration;

import static pages.HomePage.MAIN_LOGO_ELEMENT;

public class HomePageSteps extends ScenarioSteps {

    @Page
    private HomePage homePage;

    @Step
    public void consentCookies() {
        homePage.withTimeoutOf(Duration.ofSeconds(10))
                .waitFor(ExpectedConditions.visibilityOf(homePage.getConsentAll()));
        homePage.getConsentAll().waitUntilClickable().click();
    }

    @Step
    public void simpleSearchFor(String searchQuery) {
        homePage.getSearchInput().type(searchQuery);
        homePage.getSubmitSearchButton().waitUntilClickable().click();

    }

    public void waitForPageLoading() {
        homePage.withTimeoutOf(Duration.ofSeconds(5))
                .waitFor(ExpectedConditions.visibilityOfElementLocated(By.xpath(MAIN_LOGO_ELEMENT)));
    }

}
