package org.ninzacrm.objectrepositery;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {

	//declaration
		@FindBy(xpath="//select[@class='form-control']")
		private WebElement DropdownLink ;
		
		@FindBy(xpath="//input[@placeholder='Search by Contact Id']")
		private WebElement searchTextFeild ;
		
		@FindBy(xpath="//span[text()='Create Contact']")
		private WebElement CreateContactButton ;
		
		//initialization
		public ContactPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}

		//getters
		public WebElement getDropdownLink() {
			return DropdownLink;
		}

		public WebElement getSearchTextFeild() {
			return searchTextFeild;
		}

		public WebElement getCreateContactButton() {
			return CreateContactButton;
		}
		
		
}
