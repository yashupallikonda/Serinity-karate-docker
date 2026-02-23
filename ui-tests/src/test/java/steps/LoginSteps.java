package steps;

import pages.LoginPage;
import pages.DashboardPage;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

public class LoginSteps {

    @Steps
    LoginPage loginPage;

    @Steps
    DashboardPage dashboardPage;

    @Given("the user is on the login page")
    public void openLoginPage() {
        loginPage.open();
    }

    @When("the user logs in with username {string} and password {string}")
    public void login(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
        loginPage.clickLogin();
    }

    @Then("the dashboard should be displayed")
    public void dashboardDisplayed() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());
    }
}