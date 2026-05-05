package org.ninzacrm.contactmodule;


	import java.io.IOException;

	import org.ninzacrm.businessutility.BaseClass;
	import org.ninzacrm.genericutility.WebDriverUtility;
import org.ninzacrm.objectrepositery.ContactPage;
import org.ninzacrm.objectrepositery.CreateContactPage;
import org.ninzacrm.objectrepositery.DashboardPage;
import org.openqa.selenium.WebElement;
	import org.testng.Assert;
	import org.testng.Reporter;
	import org.testng.annotations.Test;

	public class TC001_VerifyUserIsAbleToContactWithMandatoryFieldsImplimentingBaseClass extends BaseClass {
		

			@Test
			public void test() throws IOException, InterruptedException {
				
				Reporter.log("@test-Test Case and Validation",true);
				
				 WebDriverUtility wutil=new WebDriverUtility();
				
				//read data from java utility file
				String RANDOMDATA = jutil.toGenerateRandomData();
				String RANDOMNUMBER = jutil.generateRandom10DigitNumber();
				
				//entering the data in contact page component
				String ORGANIZATIONNAME = futil.readDataFromExcelFile("Sheet1",6,0)+RANDOMDATA;
				String TITLE = futil.readDataFromExcelFile("Sheet1",6,1);
				String CONTACTNAME = futil.readDataFromExcelFile("Sheet1",6,4);
				String MOBILE = futil.readDataFromExcelFile("Sheet1",6,5)+RANDOMNUMBER;
				
				//VerifyUserIsAbleToCreateContactWithAllFields-Test Script
				DashboardPage dashboardpage= new DashboardPage(driver);
				dashboardpage.getContactslink().click();
				
				//to click  contact button
				ContactPage contactPage = new ContactPage(driver);
				contactPage.getCreateContactButton().click();
				
				//to create contact page
				CreateContactPage createContactPage = new CreateContactPage(driver);
				createContactPage.contactWithMandatoryFields(ORGANIZATIONNAME, TITLE, CONTACTNAME, MOBILE);
				Thread.sleep(1000);
				createContactPage.getCampaignPlusIcon().click();
				//switch window
				Thread.sleep(1000);
				wutil.toSwitchTo(driver, "Select Campaign");
				Thread.sleep(1000);	
				createContactPage.getSelectCampaignChildWindow().click();
					
				wutil.toSwitchTo(driver, "Ninza CRM");
				
				createContactPage.getCreateContactButton().click();
				
				String EXPECTEDRESULT = "Contact "+CONTACTNAME+" Successfully Added";
				System.out.println(EXPECTEDRESULT);
				
				Thread.sleep(1000);
				WebElement closeIcon = createContactPage.getTossMessageCloseIconForContact();
				wutil.toMoveToElement(driver, closeIcon);
				
				WebElement TOASTMESSAGE = createContactPage.getTossMessageForContact();
				String ACTUALRESULT = TOASTMESSAGE.getText();
				System.out.println(ACTUALRESULT);
				
				Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
				        		
		}
		}

