package org.example;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AllureListener_Class implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        try {
            Object testClass = result.getInstance();
            WebDriver driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getDeclaredField("driver")
                    .get(testClass);

            takeScreenshot(driver);
            saveTextLog("Test Failed: " + result.getThrowable());

        } catch (Exception e) {
            System.out.println("Listener Error: " + e.getMessage());
        }
    }

    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] takeScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Failure Log", type = "text/plain")
    public String saveTextLog(String message) {
        return message;
    }
}
