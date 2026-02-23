package steps;

import pages.DashboardPage;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

public class DashboardSteps {

    @Steps
    DashboardPage dashboardPage;

    @Then("the account balance should be {string}")
    public void checkBalance(String expected) {
        Assert.assertEquals(expected, dashboardPage.getBalanceText());
    }

    @Then("the dashboard should show 3 recent transactions")
    public void checkTransactions() {
        Assert.assertEquals(3, dashboardPage.getTransactionRowCount());
    }
}