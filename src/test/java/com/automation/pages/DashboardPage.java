package com.automation.pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.utils.WaitUtils;

public class DashboardPage {
	WebDriver driver;
	public DashboardPage(WebDriver driver) {
		this.driver = driver;
	}
    By dashboardHeader = By.xpath("//h1[contains(text(),'Dashboard')]");
    
    // ✅ Check Dashboard Loaded
    public boolean isDashboardLoaded() {
       return WaitUtils.waitForElement(driver, dashboardHeader).isDisplayed();
    }
//    By kpiCards = By.xpath("//div[contains(@aria-label,'KPI:')]");
//
//    public int getKpiCount() {
//        return driver.findElements(kpiCards).size();
//    }
    By kpiCards = By.xpath("//div[@role='button'][contains(@aria-label,'KPI')]");
 
    
    public void printAllKPIs() {

        WaitUtils.waitForElement(driver, kpiCards);

        List<WebElement> kpis = driver.findElements(kpiCards);

        System.out.println("Total KPI Found: " + kpis.size());

        for (WebElement kpi : kpis) {
            System.out.println(kpi.getAttribute("aria-label"));
        }
    }
    By charts = By.xpath("//section[contains(@class,'chart-container')]");
    public int getChartCount() {
		return driver.findElements(charts).size();
	}
//    public void printAllCharts() {
//        List<WebElement> allCharts = driver.findElements(charts);
//
//        System.out.println("Total Charts Found: " + allCharts.size());
//
//        for (WebElement chart : allCharts) {
//            String chartName =
//                chart.findElement(By.xpath(".//span[contains(@class,'chart-title')]")).getText();
//
//            System.out.println("Chart Name: " + chartName);
//        }
//    }
    By notificationButton =
    		By.xpath("//app-notifications//button[@aria-label='Notifications']");

    public void openNotifications() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll page to top
        js.executeScript("window.scrollTo(0,0)");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement notification =
            driver.findElement(
                By.xpath("//app-notifications//button[@aria-label='Notifications']")
            );

        // JS click
        js.executeScript("arguments[0].click();", notification);

        System.out.println("Notifications opened successfully");
    }
    By helpButton = By.xpath("//button[@aria-label='Help']");
    public void openHelp() {
    	JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll page to top
        js.executeScript("window.scrollTo(0,0)");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement notification =
            driver.findElement(
                By.xpath("//button[@aria-label='Help']")
            );

        // JS click
        js.executeScript("arguments[0].click();", notification);

        System.out.println("Help Section opened successfully");
	}
    By closeHelpButton =By.xpath("//button[@aria-label='Close help panel']");
    public void closeHelp() {
    	
    	 WaitUtils.waitForClickable(driver, closeHelpButton).click();

    	    System.out.println("Help panel closed successfully.");
    }
		
    By userProfileButton = By.id("userInfoDropdownBtn");
    public void openUserProfile() {

        List<WebElement> profiles = driver.findElements(By.id("userInfoDropdownBtn"));

        for (WebElement profile : profiles) {

            if (profile.isDisplayed()) {

                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", profile);

                System.out.println("User Profile opened successfully.");

                return;
            }
        }

        throw new RuntimeException("Visible User Profile button not found.");
    }
    public void printUserEmail() {

        List<WebElement> emails = driver.findElements(By.className("text-email"));

        System.out.println("Total Email Elements Found: " + emails.size());

        for (int i = 0; i < emails.size(); i++) {

            WebElement email = emails.get(i);

            System.out.println("Email " + i);
            System.out.println("Displayed: " + email.isDisplayed());
            System.out.println("Enabled: " + email.isEnabled());
            System.out.println("Text: " + email.getText());
        }
    }
 }//end of class

