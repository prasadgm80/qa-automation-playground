package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Utils;

/** Cart page: opened from the header, lists added products and starts checkout. */
public class CartPage extends BasePage {

    @FindBy(xpath = "//button[contains(@routerlink,'cart')]")
    private WebElement cartButton;

    @FindBy(xpath = "//button[text()='Checkout']")
    private WebElement checkoutButton;

    public CartPage(Utils utils) {
        super(utils);
        PageFactory.initElements(utils.getDriver(), this);
    }

    /** Builds the locator for the named product's row in the cart. */
    private By cartItem(String productName) {
        return By.xpath("//div[@class='cartSection']/h3[text()='" + productName + "']");
    }

    /** Opens the cart from the header "Cart" button. */
    public void navigateToCart() {
        utils.click(cartButton);
    }

    /** Returns {@code true} if the named product is listed in the cart. */
    public boolean isProductInCart(String productName) {
        return utils.isDisplayed(cartItem(productName));
    }

    /** Clicks "Checkout" to go to the order page. */
    public void checkout() {
        utils.click(checkoutButton);
    }

    /** Returns {@code true} once the order (checkout) page is open. */
    public boolean isOrderPageOpened() {
        return utils.waitForUrlContains("/order");
    }
}
