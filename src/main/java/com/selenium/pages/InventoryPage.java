package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    // --- LOCATORS ---
    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    // Constructeur
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // --- ACTIONS ---
    public void addBackpackToCart() {
        click(addBackpackButton);
    }

    public void goToCart() {
        click(cartIcon);
    }
}