package utilities;

import org.testng.Assert;

/** Central place for test assertions, so tests only call named checks. */
public final class Assertions {

    private Assertions() {
    }

    public static void assertDashboardUrlOpened(boolean opened) {
        Assert.assertTrue(opened, "Login should redirect to the dashboard URL");
    }

    public static void assertHeaderDisplayed(boolean displayed) {
        Assert.assertTrue(displayed, "Header should show Home, Orders, Cart and Sign Out");
    }

    public static void assertFilterPanelDisplayed(boolean displayed) {
        Assert.assertTrue(displayed, "Search box, category and price filters should be displayed");
    }

    public static void assertProductsDisplayed(int productCount) {
        Assert.assertTrue(productCount > 0, "Product cards should be displayed");
    }

    public static void assertResultsCountDisplayed(boolean displayed) {
        Assert.assertTrue(displayed, "Results count should be displayed");
    }

    public static void assertOrdersPageOpened(boolean opened) {
        Assert.assertTrue(opened, "Orders button should open the orders page");
    }

    public static void assertHomePageOpened(boolean opened) {
        Assert.assertTrue(opened, "Home button should open the dashboard again");
    }

    public static void assertCartPageOpened(boolean opened) {
        Assert.assertTrue(opened, "Cart button should open the cart page");
    }

    public static void assertSignedOut(boolean onLoginPage) {
        Assert.assertTrue(onLoginPage, "Sign Out should show the login page");
    }

    public static void assertProductInCart(boolean inCart, String productName) {
        Assert.assertTrue(inCart, productName + " should be listed in the cart");
    }

    public static void assertOrderPageOpened(boolean opened) {
        Assert.assertTrue(opened, "Checkout should open the order page");
    }
}
