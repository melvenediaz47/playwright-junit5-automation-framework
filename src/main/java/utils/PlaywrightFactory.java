package utils;

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    private PlaywrightFactory() {
        // Prevent object creation
    }

    public static Page getPage() {

        if (page == null) {
            
            boolean headless = ConfigReader.getBooleanProperty("headless");
           
            playwright = Playwright.create();
            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();

            options.setHeadless(headless);

            browser = playwright.chromium().launch(options);

            page = browser.newPage();
        }

        return page;
    }

    public static void closeBrowser() {

        if(browser != null) {
            browser.close();
        }

        if(playwright != null) {
            playwright.close();
        }

        page = null;
    }
}