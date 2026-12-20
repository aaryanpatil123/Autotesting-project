package com.saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyMenu() {

        login();

        driver.findElement(By.id("react-burger-menu-btn"))
              .click();

        Assert.assertTrue(
            driver.findElement(By.id("logout_sidebar_link"))
                  .isDisplayed());

        System.out.println("Menu verified");
    }

    @Test
    public void verifyLogout() {

        login();

        driver.findElement(By.id("react-burger-menu-btn"))
              .click();

        driver.findElement(By.id("logout_sidebar_link"))
              .click();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("saucedemo.com"));

        Assert.assertTrue(
            driver.findElement(By.id("login-button"))
                  .isDisplayed());

        System.out.println("Logout successful");
    }
}