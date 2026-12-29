package com.rajat.qa.listeners;

import com.rajat.qa.driver.DriverFactory;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FailureDiagnostics implements IInvokedMethodListener {

    private static final Path ARTIFACT_ROOT = Path.of("target", "failure-artifacts");

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult result) {
        boolean isSetupMethod = method.isConfigurationMethod()
                && method.getTestMethod().isBeforeMethodConfiguration();

        if ((!method.isTestMethod() && !isSetupMethod)
                || result.getStatus() != ITestResult.FAILURE) {
            return;
        }

        WebDriver driver;
        Path directory;
        try {
            driver = DriverFactory.getDriver();
            Files.createDirectories(ARTIFACT_ROOT);
            directory = Files.createTempDirectory(ARTIFACT_ROOT, result.getMethod().getMethodName() + "-");
        } catch (IOException | RuntimeException failure) {
            Reporter.log("Could not initialize browser failure artifacts: " + failure, true);
            return;
        }

        try {
            String url = driver.getCurrentUrl();
            Files.writeString(directory.resolve("url.txt"), url + System.lineSeparator());
            Allure.attachment("Page URL", "text/plain", url, AttachmentOptions.withFileExtension(".txt"));
        } catch (IOException | RuntimeException failure) {
            Reporter.log("Could not capture the failure URL: " + failure, true);
        }

        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(directory.resolve("screenshot.png"), screenshot);
            Allure.attachment("Browser screenshot", "image/png", new ByteArrayInputStream(screenshot),
                    AttachmentOptions.withFileExtension(".png"));
        } catch (IOException | RuntimeException failure) {
            Reporter.log("Could not capture the failure screenshot: " + failure, true);
        }

        Reporter.log("Browser failure artifacts: " + directory, true);
    }
}
