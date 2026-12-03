package com.omar.tests;

import com.omar.base.BaseTest;
import com.omar.pages.InventoryPage;
import com.omar.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @Test
    public void addOneProductToCart() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);

        Assert.assertEquals(inventory.getTitle(), "Products");
        inventory.addToCart("sauce-labs-backpack");
        Assert.assertEquals(inventory.getCartCount(), "1");
    }
}