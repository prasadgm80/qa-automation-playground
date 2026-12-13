package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Utils;

import java.util.List;

/**
 * Cart page: opened from the header, lists added products and starts checkout.
 */
public class PaymentMethodPage extends BasePage {

    @FindBy(xpath = "//input[@placeholder='Select Country']")
    private WebElement countryInput;

    @FindBy(xpath = "//span[@class='ng-star-inserted']")
    private List<WebElement> countryItem;

    public PaymentMethodPage(Utils utils) {
        super(utils);
        PageFactory.initElements(utils.getDriver(), this);
    }

    /**
     * Builds the locator for the named product's row in the cart.
     */
    private By cartItem(String productName) {
        return By.xpath("//div[@class='cartSection']/h3[text()='" + productName + "']");
    }

    public void selectCountry(String countryName) {
        utils.sendKeys(countryInput, countryName);
        utils.waitForVisible(countryItem);

        for (WebElement country : countryItem) {
            String countryNameText = utils.getText(country);
            boolean isCountryMatched = countryNameText.equalsIgnoreCase(countryName);
            if (isCountryMatched) {
                country.click();
                break;
            }
        }
    }
}
