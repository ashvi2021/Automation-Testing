package com.automation.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.utils.WaitUtils;

public class SidePanelPage {
	WebDriver driver;
	
	public SidePanelPage(WebDriver driver) {
		this.driver = driver;
	}
	By portfolio = By.xpath("//span[normalize-space()='Portfolio']");
	public void clickPortfolio() {
		  WebElement portfolioElement =
		            WaitUtils.waitForClickable(driver, portfolio);

		    portfolioElement.click();
		
	}
	

}
