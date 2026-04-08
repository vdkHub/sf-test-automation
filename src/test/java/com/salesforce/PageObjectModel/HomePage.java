package com.salesforce.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class HomePage {
    public WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    By loginAvatar = By.xpath("//span[contains(@class,'forceSocialPhoto')]");

    public void assertLoginAvatar(){
        WebElement element = driver.findElement(loginAvatar);
        if(element.isDisplayed()){
            System.out.println("Logged in successfully");
        }
        else{
            System.out.println("Login error");
        }
    }

}
