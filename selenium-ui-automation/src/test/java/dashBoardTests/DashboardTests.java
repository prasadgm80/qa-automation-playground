package dashBoardTests;

import base.BaseTest;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import pages.DashboardPage;
import utilities.Assertions;

/** Tests for the dashboard page layout and content. */
@Test(groups = "RegressionTests")
public class DashboardTests extends BaseTest {

    /** The user is already logged in by {@link BaseTest#setUp}. */
    @TmsLink("QAP-3")
    @Test(groups = "dashboardLoadsAfterLogin", description = "Verify Dashboard loads with header, filters and product list after valid login")
    public void dashboardLoadsAfterLogin() {
        Assertions.assertDashboardUrlOpened(dashboardPage().isDashboardUrlOpened());
        Assertions.assertHeaderDisplayed(dashboardPage().isHeaderDisplayed());
        Assertions.assertFilterPanelDisplayed(dashboardPage().isFilterPanelDisplayed());
        Assertions.assertProductsDisplayed(dashboardPage().getProductCount());
        Assertions.assertResultsCountDisplayed(dashboardPage().isResultsCountDisplayed());
    }

    @TmsLink("QAP-4")
    @Test(groups = "headerNavigationWorks", description = "Verify header navigation (Home, Orders, Cart, Sign Out) works from the Dashboard")
    public void headerNavigationWorks() {
        DashboardPage dashboard = dashboardPage();
        Assertions.assertOrdersPageOpened(dashboard.openOrders());
        Assertions.assertHomePageOpened(dashboard.openHome());
        Assertions.assertCartPageOpened(dashboard.openCart());
        Assertions.assertHomePageOpened(dashboard.openHome());
        Assertions.assertSignedOut(dashboard.signOut());
    }
}
