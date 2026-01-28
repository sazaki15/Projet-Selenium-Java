package com.selenium.tests;

import com.selenium.config.Config;
import com.selenium.pages.CheckoutPage;
import com.selenium.pages.InventoryPage;
import com.selenium.pages.LoginPage;
import com.selenium.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EndToEndTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // 1. On récupère le driver configuré
        driver = DriverFactory.getDriver();
        // 2. On ouvre le site
        driver.get(Config.BASE_URL);
    }

    @Test
    public void testCompletePurchase() throws InterruptedException {
        System.out.println("--- Début du Test Java E2E ---");

        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(Config.USERNAME, Config.PASSWORD);

        // 2. Inventaire
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();

        // 3. Checkout
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCheckout();
        checkoutPage.fillInformation("Oussama", "JavaDev", "20000");

        // Petite pause de sécurité (comme en Python) pour laisser le temps à la page de changer
        Thread.sleep(2000);

        // 4. Finish
        checkoutPage.finishOrder();

        // 5. Validation
        String message = checkoutPage.getSuccessMessage();
        System.out.println("Message reçu : " + message);

        // Assertion TestNG
        Assert.assertTrue(message.contains("Thank you"), "Le message de succès n'est pas correct !");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}