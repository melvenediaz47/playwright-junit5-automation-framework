package utils;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

import TestCases.BaseTest;

public class ScreenshotListener
        implements TestExecutionExceptionHandler {

    @Override
    public void handleTestExecutionException(
            ExtensionContext context,
            Throwable throwable)
            throws Throwable {

        ScreenshotUtil.attachScreenshot(
                BaseTest.getPage());

        throw throwable;
    }
}
