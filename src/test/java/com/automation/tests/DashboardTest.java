package com.automation.tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.DashboardPage;
import com.automation.pages.LoginPage;
import com.automation.utils.WaitUtils;

public class DashboardTest extends BaseTest {

    @Test
    public void testDashboard() {

        // 🔹 Login
        LoginPage loginPage = new LoginPage(driver);
//        loginPage.login("testuser1", "Hpdhps@123");

        // 🔹 Wait for dashboard
        WaitUtils.waitForUrlContains(driver, "dashboard");

        DashboardPage dashboard = new DashboardPage(driver);

        // 🔹 Validate dashboard loaded
        Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard not loaded");
        dashboard.printAllKPIs();
//        int chartCount = dashboard.getChartCount();
//        System.out.println("Total Charts Found: " + chartCount);
//        dashboard.printAllCharts();
        dashboard.openNotifications();
        dashboard.openHelp();
        dashboard.closeHelp();
        dashboard.openUserProfile();
        dashboard.printUserEmail();
       
       
    

    }
}