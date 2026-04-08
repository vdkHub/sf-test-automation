package com.salesforce.PageObjectModel;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonPageObjects {
    WebDriver driver;
    public static WebDriverWait wait;
    public CommonPageObjects(WebDriver driver){
        this.driver = driver;
    }
    By newButton = By.xpath("//a[@title='New']");
    By saveButton = By.xpath("//button[@name='SaveEdit']");
    By appLauncher = By.xpath("//button[@title='App Launcher']");
    By searchAppInputField = By.xpath("//input[@placeholder='Search apps and items...']");

    public void clickNewButton(){
        waitForElementToBeVisible(driver.findElement(newButton));
        waitForElementToBeClickable(driver.findElement(newButton));
        driver.findElement(newButton).click();
    }
    public void clickSaveButton(){
        waitForElementToBeVisible(driver.findElement(saveButton));
        waitForElementToBeClickable(driver.findElement(saveButton));
        driver.findElement(saveButton).click();
    }
    public void clickAndOpenSFTabs(String tabName){
        waitForElementToBeVisible(driver.findElement(By.xpath("//a[@title='"+tabName+"']")));
        waitForElementToBeClickable(driver.findElement(By.xpath("//a[@title='"+tabName+"']")));
        WebElement element = driver.findElement(By.xpath("//a[@title='"+tabName+"']"));
        element.click();
    }
    public void chooseApp(String appName) throws InterruptedException {
        //Thread.sleep(5000);
        waitForElementToBeVisible(driver.findElement(appLauncher));
        waitForElementToBeClickable(driver.findElement(appLauncher));
        driver.findElement(appLauncher).click();
        //Thread.sleep(5000);
        waitForElementToBeVisible(driver.findElement(searchAppInputField));
        waitForElementToBeClickable(driver.findElement(searchAppInputField));
        driver.findElement(searchAppInputField).sendKeys(appName);
        //Thread.sleep(5000);
        //driver.findElement(By.xpath("//a[@data-label='"+appName+"']")).click();
        waitForElementToBeVisible(driver.findElement(By.xpath("//a[@data-label='"+appName+"']")));
        waitForElementToBeClickable(driver.findElement(By.xpath("//a[@data-label='"+appName+"']")));
        WebElement element = driver.findElement(By.xpath("//a[@data-label='"+appName+"']"));
        clickByJS(driver,element);
        //Thread.sleep(5000);
    }
    public void clickByJS(WebDriver driver, WebElement element){
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        javascriptExecutor.executeScript("arguments[0].click();",element);
    }
    public void waitForElementToBeVisible(WebElement element){
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public void waitForElementToBeClickable(WebElement element){
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
