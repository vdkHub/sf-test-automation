package com.salesforce.stepDefinitions;

import com.salesforce.PageObjectModel.HomePage;
import com.salesforce.PageObjectModel.LoginPage;
import com.salesforce.PageObjectModel.PageObjectManager;
import com.salesforce.context.TestContext;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePageSteps {
    public TestContext testContext;
    public WebDriver driver;
    public HomePage homePage;
    public PageObjectManager pageObjectManager;

    public HomePageSteps(TestContext testContext){
        this.testContext = testContext;
    }
    @Then("User should be logged in successfully")

    public void userShouldBeLoggedInSuccessfully() throws InterruptedException {
        //pageObjectManager = new PageObjectManager(testContext.driver);
        homePage = testContext.pageObjectManager.getHomePage();
       // homePage = new HomePage(testContext.driver);
        Thread.sleep(10000);
        homePage.assertLoginAvatar();
        /*WebElement loginAvatar = testContext.driver.findElement(By.xpath("//span[contains(@class,'forceSocialPhoto')]"));
        if(loginAvatar.isDisplayed()){
            System.out.println("Page displayed as expected");
        }
        else{
            System.out.println("Page not displayed as expected");
        }*/
        //throw new PendingException();
    }
}