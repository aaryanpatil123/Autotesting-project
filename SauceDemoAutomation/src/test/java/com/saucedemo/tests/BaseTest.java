package com.saucedemo.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        System.out.println("SauceDemo website opened");
    }

    public void login() {

        driver.findElement(
            org.openqa.selenium.By.id("user-name"))
            .sendKeys("standard_user");

        driver.findElement(
            org.openqa.selenium.By.id("password"))
            .sendKeys("secret_sauce");

        driver.findElement(
            org.openqa.selenium.By.id("login-button"))
            .click();
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}