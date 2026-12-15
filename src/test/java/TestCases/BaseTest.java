package TestCases;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

import utils.ConfigReader;
import utils.PlaywrightFactory;
import utils.ScreenshotListener;

import org.junit.jupiter.api.extension.ExtendWith;

//@ExtendWith(ScreenshotListener.class)
public class BaseTest {

    protected static Page page;



    @BeforeEach
    public void setup() {

        page = PlaywrightFactory.getPage();
        page.setDefaultNavigationTimeout(200000);
        page.navigate(ConfigReader.getProperty("baseURL"),
        new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

    }

    @AfterEach
    public void tearDown() {

        PlaywrightFactory.closeBrowser();
    
    }

public static Page getPage() {
        return page;
}
    
}
