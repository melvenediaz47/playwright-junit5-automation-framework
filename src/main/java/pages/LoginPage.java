package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import utils.LocatorReader;

public class LoginPage {

    private Page page;
    private final String usernameLocator = LocatorReader.getLocator("LoginPage","txtUsername");
    private final String passwordLocator = LocatorReader.getLocator("LoginPage","txtPassword");
    private final String submitLocator = LocatorReader.getLocator("LoginPage","btnLogin");
    private final String invalidCredMsgLocator = LocatorReader.getLocator("LoginPage", "invalidCredError");
    private final String requiredUsernameLocator = LocatorReader.getLocator("LoginPage", "requiredUsernameField");
    private final String requiredPasswordLocator = LocatorReader.getLocator("LoginPage", "requiredPasswordField");


    public LoginPage(Page page) {
        this.page = page;
    }

    public void enterUsername(String username) {
        page.fill(usernameLocator, username);

    }

    public void enterPassword(String password) {
        page.fill(passwordLocator, password);
    }

    public void clickLoginBtn() {
        page.click(submitLocator);
    }

    public String getInvalidCredErrorMsg() {
        Locator errorMsg = page.locator(invalidCredMsgLocator);
        return errorMsg.textContent();
    }

    public boolean errorMsgInvalidCredDisplayed() {
        Locator errorMsg = page.locator(invalidCredMsgLocator);
        return errorMsg.isVisible();
    }

    public String getRequiredUsernameErrorMsg() {
        Locator errorMsg = page.locator(requiredUsernameLocator);
        return errorMsg.textContent();
    }

    public boolean errorMsgRequiredUsernameDisplayed() {
        Locator errorMsg = page.locator(requiredUsernameLocator);
        return errorMsg.isVisible();
    }

    public String getRequiredPasswordErrorMsg() {
        Locator errorMsg = page.locator(requiredPasswordLocator);
        return errorMsg.textContent();
    }

    public boolean errorMsgRequiredPasswordDisplayed() {
        Locator errorMsg = page.locator(requiredPasswordLocator);
        return errorMsg.isVisible();
    }

    
    





    

}
