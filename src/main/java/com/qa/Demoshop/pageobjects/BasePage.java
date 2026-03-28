package com.qa.Demoshop.pageobjects;

import org.openqa.selenium.WebDriver;

import com.qa.Demoshop.utilities.WebDriverActions;
import com.qa.Demoshop.utilities.WebelementActions;

public class BasePage {
protected WebDriver driver;
public WebelementActions elementActions;
public WebDriverActions driverActions;
public BasePage(WebDriver driver) {
	this.driver=driver;
	elementActions= new WebelementActions(driver);
	driverActions =new WebDriverActions(driver);
}
}
