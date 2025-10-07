package com.company.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.company.utils.ConfigReader;
import com.company.utils.DriverManager;
import com.company.utils.ScreenshotUtils;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("=== Starting Scenario: " + scenario.getName() + " ===");
        String browser = ConfigReader.getProperty("browser");
        DriverManager.setDriver(browser);
        DriverManager.getDriver().get(ConfigReader.getProperty("base.url"));
        System.out.println("Browser setup completed and navigated to: " + ConfigReader.getProperty("base.url"));
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("=== Ending Scenario: " + scenario.getName() + " ===");
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshotUtils.takeScreenshot(
                DriverManager.getDriver(), scenario.getName().replaceAll(" ", "_"));
            System.out.println("Screenshot saved: " + screenshotPath);
        }
        DriverManager.quitDriver();
        System.out.println("Browser closed");
    }
}