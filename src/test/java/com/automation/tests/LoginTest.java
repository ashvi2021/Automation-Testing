package com.automation.tests;

import org.openqa.selenium.support.ui.ExpectedConditions; 
import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() {

        LoginPage loginPage = new LoginPage(driver);
  //      loginPage.login("testuser1", "Hpdhps@123");

        wait.until(ExpectedConditions.urlContains("dashboard"));

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
}