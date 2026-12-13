package dashBoardTests;

import base.BaseTest;
import io.qameta.allure.TmsLink;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.Assertions;
import utilities.ExcelReader;

import java.lang.reflect.Method;

/** Excel-driven purchase tests for the client dashboard. */
@Test(groups = "RegressionTests")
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
    @Test(groups = "test1", dataProvider = "excelData", description = "Add a product to the cart")
    public void test1(String productName) {
        homePage().addProductToCart(productName);
    }

    /** Adds the product, verifies it is in the cart, and proceeds to checkout. */
    @TmsLink("QAP-1")
    @Test(groups = "completeOrder", dataProvider = "excelData", description = "Verify a product in the cart, proceed to checkout and select a country")
    public void completeOrder(String productName, String countryName) {
        homePage().addProductToCart(productName);
        cartPage().navigateToCart();
        Assertions.assertProductInCart(cartPage().isProductInCart(productName), productName);

        cartPage().checkout();
        Assertions.assertOrderPageOpened(cartPage().isOrderPageOpened());

        paymentMethodPage().selectCountry(countryName);
    }
}
