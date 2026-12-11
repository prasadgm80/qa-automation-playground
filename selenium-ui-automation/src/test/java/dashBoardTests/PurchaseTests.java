package dashBoardTests;

import base.BaseTest;
import io.qameta.allure.TmsLink;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.ExcelReader;

import java.lang.reflect.Method;

/** Excel-driven purchase tests for the client dashboard. */
public class PurchaseTests extends BaseTest {
    private static final String TEST_DATA_RESOURCE = "testData/testData_ClientDashBoard.xlsx";

    /** Supplies each test method with its matching rows from the Excel workbook. */
    @DataProvider(name = "excelData")
    public Object[][] excelData(Method testMethod) {
        return ExcelReader.readTestData(
                TEST_DATA_RESOURCE,
                testMethod.getDeclaringClass().getSimpleName(),
                testMethod.getName());
    }

    /** Adds the given product to the cart. */
    @TmsLink("QAP-2")
    @Test(dataProvider = "excelData")
    public void test1(String productName) {
        homePage().addProductToCart(productName);
    }

    /** Adds the product, verifies it is in the cart, and proceeds to checkout. */
    @TmsLink("QAP-1")
    @Test(dataProvider = "excelData")
    public void completeOrder(String productName, String countryName) {
        homePage().addProductToCart(productName);
        cartPage().navigateToCart();
        Assert.assertTrue(cartPage().isProductInCart(productName), productName + " should be listed in the cart");

        cartPage().checkout();
        Assert.assertTrue(cartPage().isOrderPageOpened(), "Checkout should open the order page");

        paymentMethodPage().selectCountry(countryName);
    }
}
