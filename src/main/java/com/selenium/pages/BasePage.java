package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Constructeur
    public BasePage(WebDriver driver) {
        this.driver = driver;
        // En Selenium 4 Java, le timeout se définit avec Duration.ofSeconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Méthode générique pour attendre un élément
    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Méthode pour cliquer
    public void click(By locator) {
        find(locator).click();
    }

    // Méthode pour écrire
    public void enterText(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Méthode pour lire du texte
    public String getText(By locator) {
        return find(locator).getText();
    }
}