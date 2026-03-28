package com.qa.Demoshop.base;


import java.io.FileNotFoundException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.Demoshop.factory.DriverManager;
import com.qa.Demoshop.pageobjects.Registeruserpage;
import com.qa.Demoshop.pageobjects.Welcomepage;
import com.qa.Demoshop.utilities.ReadConfigProperty;
import com.qa.Demoshop.utilities.WebDriverActions;
@Listeners(ChainTestListener.class)
public class BaseTest {
	protected WebDriver driver;
	private DriverManager manager;
	protected WebDriverActions driverActions;
	protected Welcomepage Welcomepg;
	protected Registeruserpage registeruserpg;
	protected ReadConfigProperty rcp;
	

	@BeforeClass
	public void launchBrowser() throws FileNotFoundException {
		ChainTestListener.log("Launch browser method started execution");
		rcp= new ReadConfigProperty();
		ChainTestListener.log("Readconfig is initiated");
		manager = new DriverManager();
		ChainTestListener.log("DriverManager is initiated");
	String browser= System.getProperty("browser" ,browserNameXml);
	String headless= System.getProperty("headless" , headlessXml);
	String privatemode=System.getProperty("private" , privateXml);
	if(browserNameXml!=null) {
		rcp.prop.setProperty("browserName", browser);
		
	}
	if(headlessXml!=null) {
		rcp.prop.setProperty("headless", headless);
		
	}
	if(privateXml!=null) {
		rcp.prop.setProperty("private", privatemode);
		
	}
	
	    boolean headlessstic=Boolean.parseBoolean(rcp.getProperty("headless"));
		boolean privateMode=Boolean.parseBoolean(rcp.getProperty("private"));
		driver = manager.initDriver(rcp.getProperty("browserName"), headlessstic, privateMode);
		driverActions = new WebDriverActions(driver);
		driverActions.enterUrl(rcp.getProperty("testUrl"));
	    Welcomepg=new Welcomepage(driver);
	    registeruserpg= new Registeruserpage(driver);
		
		}
@AfterMethod
public void attachScreenshot()
	
	@AfterClass(enabled = true)
	public void terminateBrowser() {
		driverActions.teardownBrowser();
	}

}
