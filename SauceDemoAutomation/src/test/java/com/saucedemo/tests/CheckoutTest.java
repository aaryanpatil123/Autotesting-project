package com.saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    public void addProductAndOpenCheckout() {

        login();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")).click();

        driver.findElement(
            By.className("shopping_cart_link")).click();

        driver.findElement(
            By.id("checkout")).click();
    }

    @Test
    public void verifyCheckoutButton() {

        login();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")).click();

        driver.findElement(
            By.className("shopping_cart_link")).click();

        Assert.assertTrue(
            driver.findElement(By.id("checkout")).isDisplayed());

        System.out.println("Checkout button verified");
    }

    @Test
    public void enterCustomerDetails() {

        addProductAndOpenCheckout();

        driver.findElement(By.id("first-name"))
              .sendKeys("Rahul");

        driver.findElement(By.id("last-name"))
              .sendKeys("Sharma");

        driver.findElement(By.id("postal-code"))
              .sendKeys("411001");

        Assert.assertEquals(
            driver.findElement(By.id("first-name"))
                  .getAttribute("value"), "Rahul");

        Assert.assertEquals(
            driver.findElement(By.id("last-name"))
                  .getAttribute("value"), "Sharma");

        Assert.assertEquals(
            driver.findElement(By.id("postal-code"))
                  .getAttribute("value"), "411001");

        System.out.println("Customer details verified");
    }

    @Test
    public void emptyCustomerValidation() {

        addProductAndOpenCheckout();

        driver.findElement(By.id("continue")).click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']"))
            .getText();

        Assert.assertTrue(
            error.contains("First Name is required"));

        System.out.println("Mandatory field validation verified");
    }

    @Test
    public void completeCheckout() {

        addProductAndOpenCheckout();

        driver.findElement(By.id("first-name"))
              .sendKeys("Rahul");

        driver.findElement(By.id("last-name"))
              .sendKeys("Sharma");

        driver.findElement(By.id("postal-code"))
              .sendKeys("411001");

        driver.findElement(By.id("continue")).click();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("checkout-step-two"));

        driver.findElement(By.id("finish")).click();

        String message = driver.findElement(
            By.className("complete-header")).getText();

        Assert.assertEquals(
            message, "Thank you for your order!");

        System.out.println("Order completed successfully");
    }
}
