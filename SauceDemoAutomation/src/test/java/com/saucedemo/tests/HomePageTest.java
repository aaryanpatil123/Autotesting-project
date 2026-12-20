package com.saucedemo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyProductPage() {

        login();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"));

        System.out.println("Product page verified");
    }

    @Test
    public void verifyProductHeading() {

        login();

        String heading = driver.findElement(
            By.className("title")).getText();

        Assert.assertEquals(heading, "Products");

        System.out.println("Product heading verified");
    }

    @Test
    public void verifyProducts() {

        login();

        List<WebElement> products = driver.findElements(
            By.className("inventory_item"));

        Assert.assertTrue(products.size() > 0);

        System.out.println(
            "Total products: " + products.size());
    }

    @Test
    public void verifyCartIcon() {

        login();

        Assert.assertTrue(
            driver.findElement(
                By.className("shopping_cart_link"))
                .isDisplayed());

        System.out.println("Cart icon verified");
    }
}