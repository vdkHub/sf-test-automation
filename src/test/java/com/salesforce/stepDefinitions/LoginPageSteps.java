package com.salesforce.stepDefinitions;

import com.salesforce.PageObjectModel.LoginPage;
import com.salesforce.PageObjectModel.PageObjectManager;
import com.salesforce.context.TestContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import utils.ConfigReader;

public class LoginPageSteps {
    //private static final Logger log = LoggerFactory.getLogger(LoginPageSteps.class);
    //WebDriver driver;
    public PageObjectManager pageObjectManager;
    public LoginPage loginPage;
    public TestContext testContext;
    public LoginPageSteps(TestContext testContext){
        this.testContext = testContext;
    }

    @Given("User opens Salesforce login url")
    public void userOpensSalesforceLoginUrl() {
        testContext.browserFactory.getDriver();
        testContext.browserFactory.launchUrl(ConfigReader.getProperties("url"));
        //testContext.browserFactory.launchUrl("https://login.salesforce.com");
        //testContext.driver = new ChromeDriver();
        //testContext.driver.get("https://login.salesforce.com");
        //throw new PendingException();
    }
    @When("User enters valid credentials")
    public void userEntersValidCredentials() {
        //pageObjectManager = new PageObjectManager(testContext.driver);
        loginPage = testContext.pageObjectManager.getLoginPage();
        //loginPage = new LoginPage(testContext.driver);
        loginPage.enterUsername(System.getenv("dev_Salesforce_username"));
        loginPage.enterPassword(System.getenv("dev_Salesforce_password"));
        loginPage.clickLoginButton();

        /*WebElement element = testContext.driver.findElement(By.xpath("//input[@id='username']"));
        //element.sendKeys("annie@developer.com");
        element.sendKeys(System.getenv("dev_Salesforce_Username"));
        //element.findElement(By.xpath("//input[@id='password']")).sendKeys("Omaha@Jan2026");
        element.findElement(By.xpath("//input[@id='password']")).sendKeys(System.getenv("dev_Salesforce_Password"));
        element.findElement(By.xpath("//input[@id='Login']")).click();
        //throw new PendingException();*/
    }

    @When("User enters invalid credentials")
    public void userEntersInvalidCredentials() {
        pageObjectManager = new PageObjectManager(testContext.driver);
        loginPage = pageObjectManager.getLoginPage();
        //LoginPage loginPage = new LoginPage(testContext.driver);
        loginPage.enterUsername(System.getenv("dev_Salesforce_username"));
        loginPage.enterPassword(System.getenv("dev_Salesforce_password"));
        loginPage.clickLoginButton();
        /*//WebElement element =
        testContext.driver.findElement(By.xpath("//input[@id='username']")).sendKeys(System.getenv("dev_Salesforce_username"));
        //element.sendKeys(System.getenv("dev_Salesforce_Username"));
        testContext.driver.findElement(By.xpath("//input[@id='password']")).sendKeys(System.getenv("dev_Salesforce_password"));
        testContext.driver.findElement(By.xpath("//input[@id='Login']")).click();*/
        //throw new PendingException();
    }

    @Then("User should see an error message")
    public void userShouldSeeAnErrorMessage() {
        //loginPage = new LoginPage(testContext.driver);
        pageObjectManager = new PageObjectManager(testContext.driver);
        loginPage = pageObjectManager.getLoginPage();
        loginPage.assertLoginError("Please check your username and password. If you still can't log in, contact your Salesforce administrator.");

        //WebElement element = testContext.driver.findElement(By.xpath("//div[@id='error' and @class='loginError']"));
        //Assert.assertEquals(element.getText(),"Please check your username and password. If you still can't log in, contact your Salesforce administrator.");

        /*if(element.getText().equals("Please check your username and password. If you still can't log in, contact your Salesforce administrator.")) {
            System.out.println("Assert successfully");
        }
        else{
            System.out.println("assert failed");
        }*/
        /*if(element.getText().contains("Please check your username and password.")) {
            System.out.println("Assert successfully");
        }
        else{
            System.out.println("assert failed");
        }*/
        //throw new PendingException();
    }
}
