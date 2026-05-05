package org.ninzacrm.objectrepositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

	//declaration
	@FindBy(xpath="//a[text()='Dashboard']")
	private WebElement DashBoardLink;
	
	@FindBy(xpath="//a[text()='Campaigns']")
	private WebElement Campaignslink;
	
	@FindBy(xpath="//a[text()='Contacts']")
	private WebElement Contactslink;
	
	@FindBy(xpath="//a[text()='Leads']")
	private WebElement LeadsLink;
	
	@FindBy(xpath="//a[text()='Opportunities']")
	private WebElement OpportunitiesLink;
	
	@FindBy(xpath="//a[text()='Products']")
	private WebElement ProductsLink;
	
	@FindBy(xpath="//a[text()='Quotes']")
	private WebElement QuotesLink;
	

	@FindBy(xpath="//a[text()='Purchase Order']")
	private WebElement PurchaseOrderLink;
	

	@FindBy(xpath="//a[text()='Sales Order']")
	private WebElement SalesOrderLink;
	

	@FindBy(xpath="//a[text()='Invoice ']")
	private WebElement InvoiceLink;
	
	@FindBy (xpath = "//div[@class='user-icon']")
	private WebElement ProfileButton;

	@FindBy (xpath = "//button[contains(text(),'✖︎')]")
	private WebElement ToastMessageCloseIcon;
	
	@FindBy(xpath = "//div[contains(text(),'Logout')]")
	private WebElement logoutlink;
	
	//initialization
		public DashboardPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}

		

		//getters
		public WebElement getDashBoardLink() {
			return DashBoardLink;
		}

		public WebElement getLogoutlink() {
			return logoutlink;
		}

		public WebElement getCampaignslink() {
			return Campaignslink;
		}

		public WebElement getContactslink() {
			return Contactslink;
		}

		public WebElement getLeadsLink() {
			return LeadsLink;
		}

		public WebElement getOpportunitiesLink() {
			return OpportunitiesLink;
		}

		public WebElement getProductsLink() {
			return ProductsLink;
		}

		public WebElement getQuotesLink() {
			return QuotesLink;
		}

		public WebElement getPurchaseOrderLink() {
			return PurchaseOrderLink;
		}

		public WebElement getSalesOrderLink() {
			return SalesOrderLink;
		}

		public WebElement getInvoiceLink() {
			return InvoiceLink;
		}



		public WebElement getProfileButton() {
			return ProfileButton;
		}



		public WebElement getToastMessageCloseIcon() {
			return ToastMessageCloseIcon;
		}
		public void logout() {
	        ToastMessageCloseIcon.click();
			ProfileButton.click();
			logoutlink.click();

		
		}

	}
	
	
	
	
	

