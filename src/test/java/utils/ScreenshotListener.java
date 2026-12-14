package utils;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import TestCases.BaseTest;



public class ScreenshotListener implements TestWatcher {

    @Override
    public void testFailed(
            ExtensionContext context,
            Throwable cause) {

 System.out.println(
            "Test Failed: "
            + context.getDisplayName());

    System.out.println(
            "Taking Screenshot...");

    ScreenshotUtil.attachScreenshot(
            BaseTest.getPage());

    System.out.println(
            "Screenshot Attached");

    
    }

    public ScreenshotListener() {

    System.out.println(
            "ScreenshotListener Created");
}
}