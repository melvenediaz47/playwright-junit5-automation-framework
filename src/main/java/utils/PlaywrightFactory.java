package utils;

import java.util.Arrays;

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
            boolean maximize = ConfigReader.getBooleanProperty("maximize");
           
            playwright = Playwright.create();
            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();

            options.setHeadless(headless);

            if (maximize) {
                    options.setArgs(Arrays.asList("--start-maximized"));
            } 

            browser = playwright.chromium().launch(options);

            if (maximize) {
                context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
            } else {
                context = browser.newContext();
            }

            page = context.newPage();

        }

        return page;
    }

    public static void closeBrowser() {

        if (context != null) {
            context.close();
        }

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }

        page = null;
        context = null;

    }
}