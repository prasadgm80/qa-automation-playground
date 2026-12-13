package dashBoardTests;

import base.BaseTest;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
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
}
