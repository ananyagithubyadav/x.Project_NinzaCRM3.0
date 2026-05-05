package org.ninzacrm.campaignmodule;


	import java.io.IOException;

import org.ninzacrm.businessutility.BaseClass;
import org.ninzacrm.objectrepositery.CampaignPage;
import org.ninzacrm.objectrepositery.CreateCampaignPage;
import org.ninzacrm.objectrepositery.DashboardPage;
import org.openqa.selenium.WebElement;
	import org.testng.Assert;
	import org.testng.Reporter;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test;
	

	

	@Listeners(org.ninzacrm.genericutility.ListenerUtility.class)

	public class TC001_VerifyUserIsAbleToCreateCampaignWithMandatoryFieldsImpementingConfigurationAnnotation extends BaseClass{
		//(retryAnalyzer = genericUtility.RetryAnalyzerUtility.class)
		
		@Test
		
		public void test() throws InterruptedException, IOException {
			Reporter.log("@test - Testcase and Validation",true);

			//RANDOM DATA
			String RANDOMDATA = jutil.toGenerateRandomData();

			//read data from external resource file
			String CAMPAIGNNAME = futil.readDataFromExcelFile("Sheet1", 3, 0)+RANDOMDATA;
			String TARGETSIZE = futil.readDataFromExcelFile("Sheet1", 3, 2);

			//VerifyUserIsAbleToCreateCampaignWithMandatoryFields - TestScript
			DashboardPage dashboardpage = new DashboardPage(driver);
			dashboardpage.getCampaignslink().click();
			
			//to click campaign button
			CampaignPage campaignpage = new CampaignPage(driver);
			campaignpage.getCreateCampaignButton().click();
			

		 	//hard wait
			Thread.sleep(1000);

			CreateCampaignPage createcampaignpage = new CreateCampaignPage(driver);
			
			createcampaignpage.getCampaignNameTextField().sendKeys(CAMPAIGNNAME);
			Thread.sleep(5000);
			createcampaignpage.getTargetSizeTextField().sendKeys(TARGETSIZE);
			createcampaignpage.getCreateCampaignButton().submit();

			//hard wait
			Thread.sleep(1000);

			String EXPECTEDRESULT = "Campaign "+CAMPAIGNNAME+ " Successfully Added";

			//hard wait
			Thread.sleep(3000);

			WebElement closeIcon = createcampaignpage.getToastMessageCloseIcon();
			wutil.toMoveToElement(driver, closeIcon);

			WebElement TOASTMESSAGE = createcampaignpage.getToastMessage();
			String ACTUALRESULT = TOASTMESSAGE.getText();

			//hard wait
			Thread.sleep(1000);

			Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
			
			System.out.println("@test done");
			//Reporter.log("Execution completed", true);
			


		}
	}

