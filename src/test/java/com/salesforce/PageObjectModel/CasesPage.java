package com.salesforce.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CasesPage
{
    WebDriver driver;
    public CasesPage(WebDriver driver){
        this.driver = driver;
    }
    //By casesTab = By.xpath("//a[@title='Cases']");
    //By newButton = By.xpath("//a[@title='New']");
    By statusPickList = By.xpath("(//label[text()='Status'])/following::button[1]");;
    By caseOriginPickList = By.xpath("(//label[text()='Case Origin'])/following::button[1]");;
    By descriptionTextArea = By.xpath("//input[@name='Name']");;
    //By saveButton = By.xpath("//button[@name='SaveEdit']");
    /*public void clickCasesTab(){
        driver.findElement(casesTab).click();
    }*/
    /*public void clickNewButton(){
        driver.findElement(newButton).click();
    }*/
    /*public void clickSaveButton(){
        driver.findElement(saveButton).click();
    }*/
    public void chooseStatus(String value){
        driver.findElement(statusPickList).click();
        WebElement element = driver.findElement(By.xpath("//strong[text()='"+value+"']"));
        element.click();
    }
    public void chooseCaseOrigin(String value){
        driver.findElement(caseOriginPickList).click();
        WebElement element = driver.findElement(By.xpath("//strong[text()='"+value+"']"));
        element.click();
    }
    public void enterDescription(String text){
        driver.findElement(descriptionTextArea).sendKeys(text);
    }
}
