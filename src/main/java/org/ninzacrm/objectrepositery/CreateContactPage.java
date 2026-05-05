package org.ninzacrm.objectrepositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {

	//declaration
		@FindBy(xpath="//input[@name='organizationName']")
		private WebElement OrganizationTextFeild ;
		
		
		@FindBy(xpath="//input[@name='title']")
		private WebElement TitleTextFeild ;
		
		
		@FindBy(xpath="//input[@name='department']")
		private WebElement DepartmentTextFeild ;
		
		@FindBy(xpath="//input[@name='officePhone']")
		private WebElement OfficePhoneTextFeild ;
		
		@FindBy(xpath="//input[@name='contactName']")
		private WebElement ContactNameTextFeild ;
		
		@FindBy(xpath="//input[@name='mobile']")
		private WebElement MobileTextFeild ;
		
		@FindBy(xpath="//input[@name='email']")
		private WebElement EmailTextFeild ;
		
		@FindBy (xpath = "//div[@class='form-group']//div//button[@type='button']//*[name()='svg']")
		private WebElement CampaignPlusIcon;

		@FindBy (xpath = "//button[contains(text(),'✖︎')]")
		private WebElement TossMessageCloseIconForContact;

		@FindBy (xpath = "//button[@class='btn btn-info']")
		private WebElement CreateContactButton;

		@FindBy (xpath = "//div[@class='Toastify__toast-body']")
		private WebElement TossMessageForContact;

		@FindBy (xpath = "//button[@onclick=selectCampaign('CAM09243', 'ShwetaRVarpe')]")
		private WebElement SelectCampaignChildWindow;
		
		//initialization
		public CreateContactPage(WebDriver driver) {
					PageFactory.initElements(driver, this);
				}

				


				
				
				//getters
				
				public WebElement getOrganizationTextFeild() {
					return OrganizationTextFeild;
				}


				public WebElement getTitleTextFeild() {
					return TitleTextFeild;
				}


				public WebElement getDepartmentTextFeild() {
					return DepartmentTextFeild;
				}


				public WebElement getOfficePhoneTextFeild() {
					return OfficePhoneTextFeild;
				}


				public WebElement getContactNameTextFeild() {
					return ContactNameTextFeild;
				}


				public WebElement getMobileTextFeild() {
					return MobileTextFeild;
				}


				public WebElement getEmailTextFeild() {
					return EmailTextFeild;
				}


				public WebElement getCampaignPlusIcon() {
					return CampaignPlusIcon;
				}


				public WebElement getTossMessageCloseIconForContact() {
					return TossMessageCloseIconForContact;
				}


				public WebElement getCreateContactButton() {
					return CreateContactButton;
				}


				public WebElement getTossMessageForContact() {
					return TossMessageForContact;
				}


				public WebElement getSelectCampaignChildWindow() {
					return SelectCampaignChildWindow;
				}

				//Method for create contact page for mandatory Fields
				public void contactWithMandatoryFields(String OrganizationName,String Title,String ContactName,String Mobile) {
					OrganizationTextFeild.sendKeys(OrganizationName);
					TitleTextFeild.sendKeys(Title);
					ContactNameTextFeild.sendKeys(ContactName);
					MobileTextFeild.sendKeys(Mobile);
					CampaignPlusIcon.click();
					SelectCampaignChildWindow.click();
					CreateContactButton.click();
				}

				//Method for create contact page for All Field
				public void contactWithAllField(String OrganizationName,String Title,String Department,String OfficePhone,String ContactName,String Mobile,String Email) {
					OrganizationTextFeild.sendKeys(OrganizationName);
					TitleTextFeild.sendKeys(Title);
					DepartmentTextFeild.sendKeys(Department);
					ContactNameTextFeild.sendKeys(ContactName);
					OfficePhoneTextFeild.sendKeys(OfficePhone);
					MobileTextFeild.sendKeys(Mobile);
					EmailTextFeild.sendKeys(Email);
					CreateContactButton.click();
				
}
}