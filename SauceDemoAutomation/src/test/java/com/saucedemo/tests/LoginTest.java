package com.saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void verifyLoginPage() {

        Assert.assertTrue(
            driver.findElement(By.id("login-button"))
                  .isDisplayed());

        System.out.println("Login page verified");
    }

    @Test(priority = 2)
    public void validLogin() {

        login();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"));

        System.out.println("Valid login successful");
    }

    @Test(priority = 3)
    public void invalidLogin() {

        driver.findElement(By.id("user-name"))
              .sendKeys("wrong_user");

        driver.findElement(By.id("password"))
              .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
              .click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']"))
            .getText();

        Assert.assertTrue(
            error.contains("Username and password"));

        System.out.println("Invalid login validation verified");
    }

    @Test(priority = 4)
    public void emptyLogin() {

        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']"))
            .getText();

        Assert.assertTrue(
            error.contains("Username is required"));

        System.out.println("Empty login validation verified");
    }
}
