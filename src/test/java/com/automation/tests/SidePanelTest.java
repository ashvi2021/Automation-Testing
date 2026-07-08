package com.automation.tests;
import org.testng.annotations.Test;
import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.pages.SidePanelPage;
import com.automation.utils.WaitUtils;


public class SidePanelTest extends BaseTest {
	@Test
	public void testSidePanel() {
		 LoginPage loginPage = new LoginPage(driver);
		 WaitUtils.waitForUrlContains(driver, "dashboard");
		 System.out.println(driver.getCurrentUrl());

	        // Create SidePanelPage object
	        SidePanelPage sidePanel = new SidePanelPage(driver);

	        // Click Portfolio
	        sidePanel.clickPortfolio();

	        System.out.println("Portfolio clicked successfully.");

		
	}

}
