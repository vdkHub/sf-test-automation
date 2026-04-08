package com.salesforce.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountsPage {
    public WebDriver driver;
    public CommonPageObjects commonPageObjects;
    public AccountsPage(WebDriver driver)
    {
        this.driver = driver;

    }
    By accountNameInputField = By.xpath("//input[@name='Name']");
    By ratingPickList = By.xpath("(//label[text()='Rating'])/following::button[1]");

    //By accountsTab = By.xpath("//a[@title='Accounts']");
    //By newButton = By.xpath("//a[@title='New']");
    //By accountNameInputField = By.xpath("//(label[text()='Account Name'])[1]");
    By ratingPickListValueHot = By.xpath("//span[text()='Hot']");
    By ratingPickListValueWarm = By.xpath("//span[text()='Warm']");
    By ratingPickListValueCold = By.xpath("//span[text()='Cold']");
    //By saveButton = By.xpath("//button[@name='SaveEdit']");


    public void enterAccountName(String  accountName){
        commonPageObjects = new CommonPageObjects(driver);
        commonPageObjects.waitForElementToBeVisible(driver.findElement(accountNameInputField));
        commonPageObjects.waitForElementToBeClickable(driver.findElement(accountNameInputField));
        driver.findElement(accountNameInputField).sendKeys(accountName);
    }
    public void choosingRatingPicklist(String value) {
        driver.findElement(ratingPickList).click();
        WebElement element = driver.findElement(By.xpath("//span[text()='"+value+"']"));
        element.click();
    }
    /*public void clickAccountsTab(){
        driver.findElement(accountsTab).click();
    }*/
    /*public void clickNewButton(){
        driver.findElement(newButton).click();
    }*/
    /* By using this method, we have to write each line of code for each picklist value. it may cause duplicates.
    Instead of this, we can use the below method, so we dont need to declare the variables also.
    public void choosingRatingPicklist(){
        driver.findElement(ratingPickList).click();
        driver.findElement(ratingPickListValueHot).click();
    }*/
    /*public void clickSaveButton(){
        driver.findElement(saveButton).click();
    }*/
}
