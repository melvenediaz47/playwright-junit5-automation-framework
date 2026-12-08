package TestCases;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import com.microsoft.playwright.Page;

import utils.ConfigReader;
import utils.PlaywrightFactory;

public class BaseTest {

    protected Page page;

    @BeforeEach
    public void setup() {

        page = PlaywrightFactory.getPage();
        page.navigate(ConfigReader.getProperty("baseURL"));

    }

    @AfterEach
    public void tearDown() {

        PlaywrightFactory.closeBrowser();
    
    }
}