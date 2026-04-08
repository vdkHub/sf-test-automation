package com.salesforce.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ContactsPage {
    WebDriver driver;
    public ContactsPage(WebDriver driver){
        this.driver = driver;
    }
    //By contactsTab = By.xpath("//a[@title='Contacts']");
    //By newButton = By.xpath("//a[@title='New']");
    By salutationPickList = By.xpath("(//label[text()='Salutation'])/following::button[1]");
    By firstNameInputField = By.xpath("//input[@name='firstName']");
    By lastNameInputField = By.xpath("//input[@name='lastName']");
    By accountLookUpField = By.xpath("(//label[text()='Account Name'])/following::input[1]");
    //By saveButton = By.xpath("//button[@name='SaveEdit']");

    /*public void clickContactsTab(){
        driver.findElement(contactsTab).click();
    }*/
    /*public void clickNewButton(){
        driver.findElement(newButton).click();
    }*/
    public void chooseSalutation(String value) {
        driver.findElement(salutationPickList).click();
        WebElement element = driver.findElement(By.xpath("//span[text()='"+value+"']"));
        element.click();
    }
    public void enterFirstName(String firstName){
        driver.findElement(firstNameInputField).sendKeys(firstName);
    }
    public void enterLastName(String lastName){
        driver.findElement(lastNameInputField).sendKeys(lastName);
    }
    public void chooseAccount(String value){
        driver.findElement(accountLookUpField).sendKeys(value);
        WebElement element = driver.findElement(By.xpath("//strong[text()='"+value+"']"));
        element.click();
    }
    /*public void clickSaveButton(){
        driver.findElement(saveButton).click();
    }*/
}
