package com.salesforce.stepDefinitions;

import com.salesforce.PageObjectModel.CommonPageObjects;
import com.salesforce.context.TestContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CommonPageSteps {
    public TestContext testContext;
    public CommonPageObjects commonPageObjects;

    public CommonPageSteps(TestContext testContext){
        this.testContext = testContext;
    }

    @Given("User clicks on {string} Tab")
    public void userClicksOnSFTab(String tabName) {
        commonPageObjects = testContext.pageObjectManager.getCommonPageObjects();
        commonPageObjects.clickAndOpenSFTabs(tabName);
        //throw new PendingException();
    }
    @When("User clicks on New Button in {string} Tab")
    public void userClicksOnNewButton(String tabName) {
        commonPageObjects = testContext.pageObjectManager.getCommonPageObjects();
        commonPageObjects.clickNewButton();
        //throw new PendingException();
    }

    @And("User clicks on Save Button in {string} Tab")
    public void userClicksOnSaveButtonInTab(String tabName) {
        commonPageObjects = testContext.pageObjectManager.getCommonPageObjects();
        commonPageObjects.clickSaveButton();
        //throw new PendingException();
    }

    @And("User chooses {string} from App Launcher")
    public void userChoosesFromAppLauncher(String appName) throws InterruptedException {
        commonPageObjects = testContext.pageObjectManager.getCommonPageObjects();
        commonPageObjects.chooseApp(appName);
    }
}
