package steps.common;

import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.annotations.Step;
import net.thucydides.core.steps.ScenarioSteps;
import org.openqa.selenium.Dimension;

import static core.properties.EnvVariables.BASE_URL;

@Slf4j
public class CommonSteps extends ScenarioSteps {

    public void openBrowser() {
        Dimension dimension = getDriver().manage().window().getSize();
        log.info("Browser screen resolution: '{}x{}'", dimension.getWidth(), dimension.getHeight());
    }

    @Step
    public void navigateToBaseUrl() {
        getDriver().manage().deleteAllCookies();
        getDriver().get(BASE_URL);
        log.info(BASE_URL);
    }

}
