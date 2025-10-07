package com.company.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import com.company.utils.ConfigReader;

@CucumberOptions(
    features = {"src/test/resources/features"},
    glue = {"com.company"},  // Changed: Scan entire com.company package
    tags = "@smoke or @regression",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber-html-reports",
        "json:target/cucumber-reports/cucumber-json-reports/Cucumber.json",
        "junit:target/cucumber-reports/cucumber-xml-reports/Cucumber.xml"
    },
    monochrome = true,
    publish = false,
    dryRun = false  // Set to true to check if all steps are implemented
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @BeforeSuite
    public void setUpSuite() {
        System.out.println("=== Test Suite Setup ===");
        System.out.println("Base URL: " + ConfigReader.getProperty("base.url"));
        System.out.println("Browser: " + ConfigReader.getProperty("browser"));
        System.out.println("=========================");
    }

    // This ensures parallel execution
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}