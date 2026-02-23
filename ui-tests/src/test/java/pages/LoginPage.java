package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

@DefaultUrl("http://banking-ui:8080/index.html")
public class LoginPage extends PageObject {

    @FindBy(id="username")
    WebElementFacade username;

    @FindBy(id="password")
    WebElementFacade password;

    @FindBy(id="loginBtn")
    WebElementFacade loginBtn;

    public void enterUsername(String user) {
        username.type(user);
    }

    public void enterPassword(String pass) {
        password.type(pass);
    }

    public void clickLogin() {
        loginBtn.click();
    }
}