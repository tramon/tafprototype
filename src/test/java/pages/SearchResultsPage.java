package pages;

import lombok.Getter;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

@Getter
public class SearchResultsPage extends PageObject {

    @FindBy(xpath = "//div[contains(@class, 'search-form')]//input[@placeholder='Search for data']")
    WebElementFacade placeholder;

}
