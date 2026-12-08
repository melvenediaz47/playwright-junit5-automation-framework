package pages;

import com.microsoft.playwright.Page;
import utils.LocatorReader;

public class LoginPage {

    private Page page;
    private final String usernameLocator = LocatorReader.getLocator("LoginPage","txtUsername");
    private final String passwordLocator = LocatorReader.getLocator("LoginPage","txtPassword");
    private final String loginButtonLocator = LocatorReader.getLocator("LoginPage","btnLogin");
    private final String invalidCredMsgLocator = LocatorReader.getLocator("LoginPage", "invalidCredError");
    private final String requiredUsernameLocator = LocatorReader.getLocator("LoginPage", "requiredUsernameField");
    private final String requiredPasswordLocator = LocatorReader.getLocator("LoginPage", "requiredPasswordField");
    private final String dashboardLocator = LocatorReader.getLocator("DashboardPage", "lblDashboard");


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
        page.click(loginButtonLocator);
    }

    public boolean isInvalidCredErrorDisplayed() {
        page.locator(invalidCredMsgLocator).waitFor();
        return page.locator(invalidCredMsgLocator).isVisible();
    }

    public boolean isRequiredUsernameErrorDisplayed() {
        page.locator(requiredUsernameLocator).waitFor();
        return page.locator(requiredUsernameLocator).isVisible();
    }

    public boolean isRequiredPasswordErrorDisplayed() {
        page.locator(requiredPasswordLocator).waitFor();
        return page.locator(requiredPasswordLocator).isVisible();
    }

    public boolean isDashboardDisplayed() {
        page.locator(dashboardLocator).waitFor();
       return page.locator(dashboardLocator).isVisible();
    }

}
