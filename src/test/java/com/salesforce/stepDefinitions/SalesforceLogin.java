/*
package com.salesforce.stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class SalesforceLogin {

    WebDriver driver;

    public static void main(String[] args) {
        SalesforceLogin login = new SalesforceLogin();
        login.launchChromeWithProfile();
    }

    public void launchChromeWithProfile() {
        try {
            // Close any existing Chrome processes to avoid profile lock
            System.out.println("Closing any existing Chrome processes...");
            try {
                Runtime.getRuntime().exec("taskkill /F /IM chrome.exe").waitFor();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("No Chrome process found (this is okay)");
            }

            // Use absolute path with proper permissions
            String userHome = System.getProperty("user.home");
            String profilePath = userHome + "\\Salesforce_Chrome_Profile";
            System.out.println("Using Chrome profile path: " + profilePath);

            // Set up ChromeOptions to use a persistent profile
            ChromeOptions options = new ChromeOptions();
            options.addArguments("user-data-dir=" + profilePath);
            options.addArguments("--start-maximized");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-plugins");

            // Initialize ChromeDriver with the profile
            driver = new ChromeDriver(options);
            System.out.println("Chrome launched successfully!");
            Thread.sleep(3000);

            // Set timeouts
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

            // Navigate to Salesforce login
            driver.get("https://login.salesforce.com");
            Thread.sleep(3000);

            // Check if already logged in (if profile has valid session)
            try {
                driver.findElement(By.xpath("//input[@id='username']"));
                // Username field exists, so not logged in yet
                System.out.println("Logging in to Salesforce...");

                driver.findElement(By.xpath("//input[@id='username']")).sendKeys(System.getenv("dev_salesforce_username"));
                driver.findElement(By.xpath("//input[@id='password']")).sendKeys(System.getenv("dev_salesforce_password"));
                driver.findElement(By.xpath("//input[@id='Login']")).click();
            } catch (Exception e) {
                System.out.println("Already logged in! Skipping login...");
            }

            // Keep browser open
            System.out.println("\n" + "=".repeat(70));
            System.out.println("Browser launched with persistent profile");
            System.out.println("Profile location: " + profilePath);
            System.out.println("=".repeat(70));
            System.out.println("\nComplete OTP if prompted.");
            System.out.println("Next run will reuse this profile and skip OTP!");
            System.out.println("Press Ctrl+C to close when done.");
            System.out.println("=".repeat(70) + "\n");

            // Keep running until manually stopped
            Thread.sleep(Long.MAX_VALUE);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            if (driver != null) {
                driver.quit();
            }
        }
    }

}*/
