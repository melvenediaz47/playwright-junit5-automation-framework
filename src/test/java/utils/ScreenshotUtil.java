package utils;

import io.qameta.allure.Allure;
import com.microsoft.playwright.Page;

import java.io.ByteArrayInputStream;

public class ScreenshotUtil {

    public static void attachScreenshot(Page page) {

    System.out.println("Inside ScreenshotUtil");

    byte[] screenshot =
            page.screenshot();

    System.out.println(
            "Screenshot Length = "
                    + screenshot.length);

     Allure.addAttachment(
             "Failure Screenshot",
             "image/png",
             new ByteArrayInputStream(
                     screenshot),
             ".png");

    System.out.println(
            "Attachment Added To Allure");
    }   
}