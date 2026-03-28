package com.qa.Demoshop.utilities;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import Frameworkconstants.java.Frameworkconstant;

public class WaitStrategy {
	private FluentWait<WebDriver> fluentWait;
	public WaitStrategy(WebDriver driver) {
		fluentWait= new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(Frameworkconstant.SHORT_WAIT_PERIOD))
				.pollingEvery(Duration.ofSeconds(Frameworkconstant.MEDIUM_WAIT_PERIOD));
			//	.ignoring(NoSuchElementException.class).ignoring(StaleElemengtReferenceException.class);
	}
	
		public WebElement waitforElementPresence(By locator) 
		{
			return fluentWait.until(ExpectedConditions.presenceOfElementLocated(locator));
			
		}
		public WebElement waitforVisibleElement(By locator) {
			return fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			
		}
		public Alert waitForAlertPresence() {
			return fluentWait.until(ExpectedConditions.alertIsPresent());
		}
		public Boolean waitForUrlContains(String expectedUrl) {
			return fluentWait.until(ExpectedConditions.urlContains(expectedUrl));
		}
		public Boolean waitForTitlleContains(String expectedUrl)	{
			return fluentWait.until(ExpectedConditions.titleContains(expectedUrl));
		}
		}
			
		
	


