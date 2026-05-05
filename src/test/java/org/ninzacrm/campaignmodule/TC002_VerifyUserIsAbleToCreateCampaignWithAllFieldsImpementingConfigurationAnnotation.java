package org.ninzacrm.campaignmodule;



	import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.ninzacrm.objectrepositery.CampaignPage;
import org.ninzacrm.objectrepositery.CreateCampaignPage;
import org.ninzacrm.objectrepositery.DashboardPage;
import org.openqa.selenium.WebElement;
	import org.testng.Assert;
	import org.testng.Reporter;



	public class TC002_VerifyUserIsAbleToCreateCampaignWithAllFieldsImpementingConfigurationAnnotation extends BaseClass {
		public void test() throws InterruptedException, IOException {
			Reporter.log("@test - Testcase and Validation",true);

			//read data from java utility file
			String RANDOMDATA = jutil.toGenerateRandomData();
			
			//entering the data in campaign page component
			String CAMPAIGNNAME = futil.readDataFromExcelFile("Sheeet1", 3, 0)+RANDOMDATA;
			String CAMPAIGNSTATUS = futil.readDataFromExcelFile("Sheet1", 3, 1);
			String TARGETSIZE = futil.readDataFromExcelFile("Sheet1", 3, 2);
			String EXPECTEDCLOSEDATE = futil.readDataFromExcelFile("Sheet1", 3, 3);
			String TARGETAUDIANCE = futil.readDataFromExcelFile("Sheer1", 3, 4);
			String DESCRIPTION = futil.readDataFromExcelFile("Sheet1", 3, 5);
			
			//VerifyUserIsAbleToCreateCampaignWithAllFields-Test Script````````````
			DashboardPage dashboardPage = new DashboardPage(driver);
			dashboardPage.getCampaignslink().click();
			
			//To click campaign page
			CampaignPage campaignPage = new CampaignPage(driver);
			campaignPage.getCreateCampaignButton().click();
			
			//To create campaign page
			CreateCampaignPage creatececampaignpage = new CreateCampaignPage(driver);
			creatececampaignpage.withAllFields(CAMPAIGNNAME, CAMPAIGNSTATUS, TARGETSIZE, EXPECTEDCLOSEDATE, TARGETAUDIANCE, DESCRIPTION);
			
			creatececampaignpage.getCampaignNameTextField().sendKeys(CAMPAIGNNAME);
			creatececampaignpage.getTargetSizeTextField().sendKeys(TARGETSIZE);
		    creatececampaignpage.getCreatePageButton().click();
			
			String EXPECTEDRESULT = "Campaign "+CAMPAIGNNAME+" Successfully Added";
			
			Thread.sleep(500);
			
			WebElement CloseIcon = creatececampaignpage.getToastMessageCloseIcon();
			wutil.toMoveToElement(driver, CloseIcon);
			
			WebElement TOASTMESSAGE = creatececampaignpage.getToastMessage();
			String ACTUALRESULT = TOASTMESSAGE.getText();
			
			Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
		}
	}

