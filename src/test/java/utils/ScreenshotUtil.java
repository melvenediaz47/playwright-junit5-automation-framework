package utils;

import io.qameta.allure.Allure;
import com.microsoft.playwright.Page;

import java.io.ByteArrayInputStream;

public class ScreenshotUtil {

    public static void attachScreenshot(Page page) {

        byte[] screenshot =
            page.screenshot();

        Allure.addAttachment(
            "Failure Screenshot",
            "image/png",
            new ByteArrayInputStream(
                    screenshot),
            ".png");
    }
}