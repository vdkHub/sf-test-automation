package com.salesforce.stepDefinitions;

import com.salesforce.PageObjectModel.AccountsPage;
import com.salesforce.PageObjectModel.CommonPageObjects;
import com.salesforce.context.TestContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccountsPageSteps {
    public TestContext testContext;
    AccountsPage accountsPage;
    public  AccountsPageSteps(TestContext testContext){
        this.testContext = testContext;
    }

    //passing parameters from feature file
    @Then("User creates new Account by populating {string} and {string} fields")
    public void userCreatesNewAccountByPopulatingAndFields(String accName, String rating) {
        accountsPage  = testContext.pageObjectManager.getAccountsPage();
        accountsPage.enterAccountName(accName);
        accountsPage.choosingRatingPicklist(rating);
    }
    //same method with parameter and for any datatype
    /*@Then("^User creates new Account by populating (.+) and (.+) fields$")
    public void userCreatesNewAccountByPopulatingAndFields(String accName, String rating) {
        accountsPage  = testContext.pageObjectManager.getAccountsPage();
        accountsPage.enterAccountName(accName);
        accountsPage.choosingRatingPicklist(rating);
    }*/
    //method used without any parameters
    /*@Then("User creates new Account by populating mandatory fields")
    public void userCreatesNewAccountByPopulatingMandatoryFields() {
        accountsPage  = testContext.pageObjectManager.getAccountsPage();
        accountsPage.enterAccountName("Automation Account");
        accountsPage.choosingRatingPicklist("Hot");
        //throw new PendingException();
    }*/
}
