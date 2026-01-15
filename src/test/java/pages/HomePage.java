package pages;

import lombok.Getter;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

@Getter
public class HomePage extends PageObject {

    public static final String MAIN_LOGO_ELEMENT = "//div[@class='search--logo-ukraine']";

    @FindBy(xpath = "//div[@class='search--logo-ukraine']")
    WebElementFacade mainLogo;

    @FindBy(xpath = "//div[@class='consent-modal']//div[contains(@class, 'primary-button')]")
    WebElementFacade consentAll;

    @FindBy(xpath = "//input[@id='edit-query']")
    WebElementFacade searchInput;

    @FindBy(xpath = "//div[@class='menu__search']//button[contains(@class, 'search-mode-toggle__search active')]")
    WebElementFacade simpleSearchToggle;

    @FindBy(xpath = "//button[@id='edit-submit-search']")
    WebElementFacade submitSearchButton;

}
