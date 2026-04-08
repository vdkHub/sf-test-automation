package com.salesforce.stepDefinitions;

import com.salesforce.PageObjectModel.ContactsPage;
import com.salesforce.context.TestContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;

public class ContactsPageSteps {
    public TestContext testContext;
    public ContactsPage contactsPage;
    public  ContactsPageSteps(TestContext testContext){
        this.testContext = testContext;
    }
    @Then("User creates new Contact by populating mandatory fields")
    public void userCreatesNewContactByPopulatingMandatoryFields() {
        contactsPage = testContext.pageObjectManager.getContactsPage();
        contactsPage.chooseAccount("ABC");
        contactsPage.chooseSalutation("Mr.");
        contactsPage.enterFirstName("AN");
        contactsPage.enterLastName("df");
        //throw new PendingException();
    }
}
