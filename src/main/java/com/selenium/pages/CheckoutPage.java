package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    // --- LOCATORS ---
    private By checkoutButton = By.id("checkout");
    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By zipInput = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By successMessage = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // --- ACTIONS ---
    public void clickCheckout() {
        click(checkoutButton);
    }

    public void fillInformation(String first, String last, String zip) {
        enterText(firstNameInput, first);
        enterText(lastNameInput, last);
        enterText(zipInput, zip);
        click(continueButton);
    }

    public void finishOrder() {
        click(finishButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}