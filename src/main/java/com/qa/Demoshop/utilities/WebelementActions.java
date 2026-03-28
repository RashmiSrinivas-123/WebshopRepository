package com.qa.Demoshop.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebelementActions extends BaseUtility{

	public WebelementActions(WebDriver driver) {
		super(driver);
	}
	public WebElement getElement(By locator) {
		
		return waitStrategy.waitforVisibleElement(locator);
	}
	public void clickOnElement(By locator) {
		getElement(locator).click();
	}
	public void clearValue(By locator) {
		getElement(locator).clear();
	}
	public void enterValue(By locator , String Value) {
		clearValue(locator);
		getElement(locator).sendKeys(Value);
	}
	public String fetchElementText(By locator) {
		return getElement(locator).getText();
	}
	
	public Boolean elementDisplayedonUI(By locator)
	{
    return getElement(locator).isDisplayed();
	}
	
	
	

}
