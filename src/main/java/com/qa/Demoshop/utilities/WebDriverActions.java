package com.qa.Demoshop.utilities;

import org.openqa.selenium.WebDriver;

public class WebDriverActions extends BaseUtility{
	public WebDriverActions(WebDriver driver) {
		super(driver);
	}
	public void enterUrl(String url) {
		driver.get(url);
	}
public String getPageUrl() {
	return driver.getCurrentUrl();
}
public String getPagetTitle() {
	return driver.getCurrentUrl();
}
public void maximizebrowser() {
 driver.manage().window().maximize();
}
public void teardownBrowser() {
	driver.quit();
}

}

