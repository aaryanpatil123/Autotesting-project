package com.saucedemo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductNames() {

        login();

        List<WebElement> names = driver.findElements(
            By.className("inventory_item_name"));

        Assert.assertTrue(names.size() > 0);

        for (WebElement name : names) {
            System.out.println(name.getText());
        }
    }

    @Test
    public void verifyProductPrices() {

        login();

        List<WebElement> prices = driver.findElements(
            By.className("inventory_item_price"));

        Assert.assertTrue(prices.size() > 0);

        for (WebElement price : prices) {
            System.out.println("Price: " + price.getText());
        }
    }

    @Test
    public void verifySortingDropdown() {

        login();

        WebElement dropdown = driver.findElement(
            By.className("product_sort_container"));

        Select select = new Select(dropdown);

        select.selectByValue("lohi");

        Assert.assertEquals(
            select.getFirstSelectedOption().getText(),
            "Price (low to high)");

        System.out.println("Sorting verified");
    }

    @Test
    public void addProductToCart() {

        login();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack"))
            .click();

        String cartCount = driver.findElement(
            By.className("shopping_cart_badge"))
            .getText();

        Assert.assertEquals(cartCount, "1");

        System.out.println("Product added to cart");
    }
}