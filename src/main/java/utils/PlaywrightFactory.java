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
            
            playwright = Playwright.create();
            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();

            browser = playwright.chromium().launch(new BrowserType.LaunchOptions());

            boolean headless = ConfigReader.getBooleanProperty("headless");
            options.setHeadless(headless);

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