package com.salesforce.context;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.ConfigReader;

public class BrowserFactory {
    WebDriver driver;

    public WebDriver getDriver(){
        if (driver == null) {
            if(ConfigReader.getProperties("browser").equals("chrome")){
                driver = new ChromeDriver();
                driver.manage().window().maximize();
            }
        else if(ConfigReader.getProperties("browser").equals("edge")){
                driver = new EdgeDriver();
                driver.manage().window().maximize();
            }

        }
        return driver;
    }
    public void launchUrl(String url){
        driver.get(url);
    }
}
