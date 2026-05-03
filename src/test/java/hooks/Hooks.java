package hooks;

import core.ConfigReader;
import core.DriverFactory;
import core.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.AllureAttachmentHelper;
import utils.ExtentReportManager;
import utils.ScreenshotUtils;
import com.aventstack.extentreports.MediaEntityBuilder;

import java.util.Base64;

public class Hooks {

    @Before(order = 0)
    public void startScenario(Scenario scenario) {
        TestContext.setScenario(scenario);
        DriverFactory.createDriver();
        DriverFactory.getDriver().get(ConfigReader.getBaseUrl());
        ExtentReportManager.startTest(scenario.getName());
        ExtentReportManager.getTest().info("Execution: browser=" + ConfigReader.getBrowser()
                + ", mode=" + ConfigReader.getExecutionMode());
    }

    @After(order = 0)
    public void endScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                AllureAttachmentHelper.attachNote("Scenario", scenario.getName());
                if (ConfigReader.screenshotOnFailure()) {
                    byte[] png = ScreenshotUtils.capturePng(DriverFactory.getDriver());
                    AllureAttachmentHelper.attachScreenshotPng("failure", png);
                    String b64 = Base64.getEncoder().encodeToString(png);
                    ExtentReportManager.getTest().fail(
                            "Scenario failed. See Allure for PNG attachment.",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(b64).build());
                } else {
                    ExtentReportManager.getTest().fail("Scenario failed. Screenshots disabled.");
                }
            } else {
                ExtentReportManager.getTest().pass("Scenario passed");
            }
        } catch (Exception e) {
            AllureAttachmentHelper.attachNote("Hook teardown issue", e.getMessage());
        } finally {
            DriverFactory.quitDriver();
            ExtentReportManager.removeTest();
            TestContext.clearScenario();
        }
    }
}
