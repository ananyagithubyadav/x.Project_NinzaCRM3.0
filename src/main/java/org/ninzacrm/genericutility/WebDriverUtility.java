 package org.ninzacrm.genericutility;

import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {

	
	/**
	 * This method is used to maximize the browser window
	 * @param driver
	 */
	public void toMaximize(WebDriver driver) {
		//maximize browser
		driver.manage().window().maximize();
	}
	
	/**
	 * This method is used to minimize the browser window.
	 * @param driver
	 */
	public void toMinimize(WebDriver driver) {
		//minimize browser
		driver.manage().window().minimize();
	}
	
	/**
	 * This method is used to full screen the browser window.
	 * @param driver
	 */
	public void toFullScreen(WebDriver driver) {
		//full screen browser
		driver.manage().window().fullscreen();
	}
	
	/**
	 * This method is used to set browser height and width
	 * @param driver
	 * @param width
	 * @param height
	 */
	public void toSetSize(WebDriver driver,int width,int height)
	{
		Dimension d= new Dimension(width,height);
		driver.manage().window().setSize(d);
		
	}
	/**
	 * This method is used to capture height and width of the browser.
	 * @param driver
	 * @return
	 */
	public Dimension toGetSize(WebDriver driver) {
		Dimension result=driver.manage().window().getSize();
		
		return result;
	}
	/**
	 * This method is used to set browser  position x,y.
	 * @param driver
	 * @param X
	 * @param Y
	 */
	public void toSetPosition(WebDriver driver,int X,int Y ) {
		Point p =new Point(X, Y);
		driver.manage().window().setPosition(p);
	}
	/**
	 * This method is used to capture x, y coordinates of the browser.
	 * @param driver
	 * @return
	 */
	public Point toGetPosition(WebDriver driver) {
		Point p = new Point(0, 0);
		Point result = driver.manage().window().getPosition();
		return result;
	}
	
	/**
	 * This method is used to select by index
	 * @param element
	 * @param index
	 */
	
	public void toSelectByIndex(WebElement element , int index) {
		
		Select sc= new Select(element);
		
		sc.selectByIndex(index);
	}
	/**
	 * This method is used to select by value.
	 * @param element
	 * @param value
	 */
	public void toSelectByValue(WebElement element, String value) {
		Select sc= new Select(element);
		
		sc.selectByValue(value);
		
	}
	/**
	 * This method is used to select by visible text.
	 * @param element
	 * @param text
	 */
	public void toSelectByVisibleText(WebElement element,String text) {
		Select sc =new Select(element);
		sc.selectByVisibleText(text);
	}
	/**
	 * This method is used to scroll by amount.
	 * @param driver
	 * @param x
	 * @param y
	 */
	
	public void toScrollByAmount(WebDriver driver, int x,int y) {
		Actions act = new Actions(driver);
		act.scrollByAmount(x,y).perform();
	}
	/**
	 * This method is used to scroll by element.
	 * @param driver
	 * @param element
	 */
	public void toScrollByElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element);
		
	}
	/**
	 * This method is used to move driver control from window
	 * @param driver
	 * @param element
	 */
	public void toMoveToElement(WebDriver driver,WebElement element) {
		Actions act= new Actions(driver);
	
		act.moveToElement(element).perform();
		
	}
	
	public void toSwitchTo(WebDriver driver, String WindowTitle) {
		Set<String> allsessionID = driver.getWindowHandles();
		for(String string : allsessionID) {
		driver.switchTo().window(string);
		String title = driver.getTitle();
	
		if(title.contains(WindowTitle)) {
			break;
		}
	}
}

	public void toImplicitlyWait(WebDriver driver, int i) {
		// TODO Auto-generated method stub
		
	}
}