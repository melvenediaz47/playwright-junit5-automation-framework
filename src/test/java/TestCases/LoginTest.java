package TestCases;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.microsoft.playwright.Page;

import pages.LoginPage;
import utils.ConfigReader;
import utils.PlaywrightFactory;
import utils.TestDataReader;

public class LoginTest {

    private Page page;
    private LoginPage loginPage;
    private final String validUsername = TestDataReader.getTestData("LoginData", "validUser", "username");
    private final String validPassword = TestDataReader.getTestData("LoginData", "validUser", "password");
    private final String invalidUsername = TestDataReader.getTestData("LoginData", "invalidCredentials", "username");
    private final String invalidPassword = TestDataReader.getTestData("LoginData", "invalidCredentials", "password");
    private final String blankUsername = TestDataReader.getTestData("LoginData", "blankCredentials", "username");
    private final String blankPassword = TestDataReader.getTestData("LoginData", "blankCredentials", "password");


    @BeforeEach
    public void setup() {

        page = PlaywrightFactory.getPage();
        page.navigate(ConfigReader.getProperty("baseURL"));
        loginPage = new LoginPage(page);

    }

    @Test
    public void validLoginTest() {

        loginPage.enterUsername(validUsername);
        loginPage.enterPassword(validPassword);
        loginPage.clickLoginBtn();
        assertTrue(loginPage.isDashboardDisplayed());

    }

    @Test
    public void invalidLoginTest() {

        loginPage.enterUsername(invalidUsername);
        loginPage.enterPassword(invalidPassword);
        loginPage.clickLoginBtn();
        assertTrue(loginPage.isInvalidCredErrorDisplayed());

    }

    @Test 
    public void invalidUsernameTest() {

        loginPage.enterUsername(invalidUsername);
        loginPage.enterPassword(validPassword);
        loginPage.clickLoginBtn();
        assertTrue(loginPage.isInvalidCredErrorDisplayed());

    }

    @Test 
    public void invalidPasswordTest() {

        loginPage.enterUsername(validUsername);
        loginPage.enterPassword(invalidPassword);
        loginPage.clickLoginBtn();
        assertTrue(loginPage.isInvalidCredErrorDisplayed());

    }

    @Test 
    public void blankUsernameTest() {

        loginPage.enterUsername(blankUsername);
        loginPage.enterPassword(validPassword);
        loginPage.clickLoginBtn();       
        assertTrue(loginPage.isRequiredUsernameErrorDisplayed());

    }

    @Test 
    public void blankPasswordTest() {

        loginPage.enterUsername(validUsername);
        loginPage.enterPassword(blankPassword);
        loginPage.clickLoginBtn();
        assertTrue(loginPage.isRequiredPasswordErrorDisplayed());

    }

    @Test 
    public void blankFieldsTest() {

        loginPage.enterUsername(blankUsername);
        loginPage.enterPassword(blankPassword);
        loginPage.clickLoginBtn();
        assertTrue(loginPage.isRequiredUsernameErrorDisplayed());
        assertTrue(loginPage.isRequiredPasswordErrorDisplayed());

    }

    @AfterEach
    public void tearDown() {

        PlaywrightFactory.closeBrowser();
        

    }
}