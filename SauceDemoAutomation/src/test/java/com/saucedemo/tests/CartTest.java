package com.saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void openCart() {

        login();

        driver.findElement(
            By.id("shopping_cart_container")).click();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("cart.html"));

        System.out.println("Shopping cart opened");
    }

    @Test
    public void verifyCartProduct() {

        login();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")).click();

        driver.findElement(
            By.className("shopping_cart_link")).click();

        String product = driver.findElement(
            By.className("inventory_item_name")).getText();

        Assert.assertEquals(
            product, "Sauce Labs Backpack");

        System.out.println("Cart product verified");
    }

    @Test
    public void removeProductFromCart() {

        login();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")).click();

        driver.findElement(
            By.className("shopping_cart_link")).click();

        driver.findElement(
            By.id("remove-sauce-labs-backpack")).click();

        Assert.assertEquals(
            driver.findElements(
                By.className("cart_item")).size(), 0);

        System.out.println("Product removed from cart");
    }
}