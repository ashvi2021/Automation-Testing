package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automation.utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    // 🔹 Locators
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton = By.id("kc-login");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 🔥 Login Method
    public void login(String username, String password) {

        // Wait for redirect to auth page
        WaitUtils.waitForUrlContains(driver, "auth");

        // Wait and enter username
        WaitUtils.waitForElement(driver, usernameField).sendKeys(username);

        // Enter password
        driver.findElement(passwordField).sendKeys(password);

        // Click login
        driver.findElement(loginButton).click();
    }
}