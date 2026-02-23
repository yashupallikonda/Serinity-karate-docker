package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class DashboardPage extends PageObject {

    @FindBy(id="balance")
    WebElementFacade balance;

    @FindBy(css="table")
    WebElementFacade table;

    public String getBalanceText() {
        return balance.getText();
    }

    public int getTransactionRowCount() {
        return table.thenFindAll("tr").size();
    }

    public boolean isDashboardDisplayed() {
        return balance.isVisible();
    }
}