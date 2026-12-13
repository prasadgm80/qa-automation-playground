package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Utils;

import java.util.List;

/** Dashboard page: header, filter panel and product list. */
public class DashboardPage extends BasePage {

    @FindBy(css = "button[routerlink*='dashboard']")
    private WebElement homeButton;

    @FindBy(css = "button[routerlink*='myorders']")
    private WebElement ordersButton;

    @FindBy(css = "button[routerlink*='cart']")
    private WebElement cartButton;

    @FindBy(xpath = "//button[contains(.,'Sign Out')]")
    private WebElement signOutButton;

    @FindBy(xpath = "//section[@id='sidebar']//input[@formcontrolname='productName']")
    private WebElement searchInput;

    @FindBy(xpath = "//section[@id='sidebar']//input[@formcontrolname='minPrice']")
    private WebElement minPriceInput;

    @FindBy(xpath = "//section[@id='sidebar']//input[@formcontrolname='maxPrice']")
    private WebElement maxPriceInput;

    @FindBy(xpath = "//section[@id='sidebar']//h6[normalize-space()='Categories']")
    private WebElement categoryFilter;

    @FindBy(css = "div.card-body")
    private List<WebElement> productCards;

    @FindBy(css = "#res")
    private WebElement resultsCount;

    public DashboardPage(Utils utils) {
        super(utils);
        PageFactory.initElements(utils.getDriver(), this);
    }

    public boolean isDashboardUrlOpened() {
        return utils.waitForUrlContains("/dashboard/dash");
    }

    /** Returns {@code true} when Home, Orders, Cart and Sign Out are all displayed. */
    public boolean isHeaderDisplayed() {
        return utils.isDisplayed(homeButton)
                && utils.isDisplayed(ordersButton)
                && utils.isDisplayed(cartButton)
                && utils.isDisplayed(signOutButton);
    }

    /** Returns {@code true} when the search box, category and price filters are displayed. */
    public boolean isFilterPanelDisplayed() {
        return utils.isDisplayed(searchInput)
                && utils.isDisplayed(categoryFilter)
                && utils.isDisplayed(minPriceInput)
                && utils.isDisplayed(maxPriceInput);
    }

    public int getProductCount() {
        utils.waitForFirstVisible(productCards);
        return productCards.size();
    }

    public boolean isResultsCountDisplayed() {
        return utils.isDisplayed(resultsCount);
    }
}
