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

    ScreenshotUtil.attachScreenshot(
            BaseTest.getPage());
    
    }

    public ScreenshotListener() {

    System.out.println(
            "ScreenshotListener Created");
}
}