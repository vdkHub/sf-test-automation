package com.salesforce.stepDefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.salesforce.context.TestContext;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class Hooks  {
    public TestContext testContext;
    public Hooks(TestContext testContext){
        this.testContext = testContext;
    }
    @BeforeAll
    public static void beforeAll(){
        ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter("target/ExtentReports.html");
        TestContext.extentReports = new ExtentReports();
        TestContext.extentReports.attachReporter(extentSparkReporter);
    }
    @Before
    public void initiateTest(io.cucumber.java.Scenario scenario){
        TestContext.extentTest = TestContext.extentReports.createTest(scenario.getName());
        TestContext.extentTest.log(Status.INFO,"Starting the Scenario: "+ scenario.getName());
//        TestContext.extentTest = TestContext.extentReports.createTest(Scenario.getGherkinName());
//        TestContext.extentTest.log(Status.INFO,"Starting the Scenario: "+ Scenario.getGherkinName());
    }
    @After
    public void cleanUp(Scenario scenario){
        //driver.quit;
        if(!scenario.isFailed()){
            TestContext.extentTest.log(Status.PASS, "Scenario passed successfully");
        }
        else{
            TestContext.extentTest.log(Status.FAIL, "Scenario failed");
        }
        testContext.browserFactory.getDriver().quit();
    }
    @AfterAll
    public static void AfterAll(){
        TestContext.extentReports.flush();
    }
    public String captureScreenShot(String stepName){
        WebDriver driver = testContext.browserFactory.getDriver();
        File screenshot = (TakesScreenshot)driver.getScreenshotAs(OutputType.FILE);
    }
}
