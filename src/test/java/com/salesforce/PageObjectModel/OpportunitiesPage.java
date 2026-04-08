package com.salesforce.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OpportunitiesPage {
    WebDriver driver;
    public OpportunitiesPage(WebDriver driver){
        this.driver = driver;
    }
    //By opportunitiesTab = By.xpath("//a[@title='Opportunities']");
    //By newButton = By.xpath("//a[@title='New']");
    By opportunityNameInputField = By.xpath("//input[@name='Name']");
    By accountLookUp = By.xpath("(//label[text()='Account Name'])/following::input[1]");
    By amountInputField = By.xpath("//input[@name='Amount']");
    By closeDateField = By.xpath("//input[@name='CloseDate']");
    By stagePickList = By.xpath("(//label[text()='Stage'])/following::button[1]");
    //By saveButton = By.xpath("//button[@name='SaveEdit']");

    /*public void clickOpportunitiesTab(){
        driver.findElement(opportunitiesTab).click();
    }*/
    /*public void clickNewButton(){
        driver.findElement(newButton).click();
    }*/
    public void enterOpportunityName(String value){
        driver.findElement(opportunityNameInputField).sendKeys(value);
    }
    public void chooseAccount(String value){
        driver.findElement(accountLookUp).sendKeys(value);
        WebElement element = driver.findElement(By.xpath("//strong[text()='"+value+"']"));
        element.click();
    }
    //in the method, pass amount as int, then convert it to string, sendKeys(String.valueOf(amount) or pass as string
    public void enterAmount(int amount){
        driver.findElement(amountInputField).sendKeys(String.valueOf(amount));
    }
    //or
    public void enterAmount(String amount){
        driver.findElement(amountInputField).sendKeys(amount);
    }
    /*public void clickSaveButton(){
        driver.findElement(saveButton).click();
    }*/
    //date pass it as string date. pass the date in the format given in the UI
    public void enterDate(String date){
        driver.findElement(closeDateField).sendKeys(date);
    }
    public void chooseStage(String value){
        driver.findElement(stagePickList).click();
        WebElement element = driver.findElement(By.xpath("//strong[text()='"+value+"']"));
        element.click();
    }
}
