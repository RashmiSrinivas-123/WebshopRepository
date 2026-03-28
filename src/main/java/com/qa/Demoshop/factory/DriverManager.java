package com.qa.Demoshop.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;

import com.qa.Demoshop.errors.ErrorMessages;
import com.qa.Denoshop.exceptions.FrameworkExceptions;

public class DriverManager {
//private WebDriver driver;
	public static ThreadLocal<WebDriver> threadDriver = new ThreadLocal();

	public WebDriver initDriver(String browserName,Boolean headless , Boolean privateMode){
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			ChromeOptions copts	=Driveroptions.getChromeoptions(headless, privateMode);
			threadDriver.set(new ChromeDriver(copts));
			break;
		case "edge":
			EdgeOptions Eopts	=Driveroptions.getEdgeoptions(headless,privateMode);
			threadDriver.set(new EdgeDriver(Eopts));
			break;
		case "firefox":
			FirefoxOptions fopts= Driveroptions.getFirefoxoptions(headless,privateMode);
			threadDriver.set(new FirefoxDriver(fopts));
			break;
		default:
			// Reporter.log(browserName + ErrorMessages.browserErrorMsg,true);
//		throw new FrameworkExceptions("You have entered invalid browser" + "\n" + "It supports only Chrome/Edge/Safari");

		}
		return getDriver();

	}

	public static WebDriver getDriver() {
		return threadDriver.get();
	}

}
