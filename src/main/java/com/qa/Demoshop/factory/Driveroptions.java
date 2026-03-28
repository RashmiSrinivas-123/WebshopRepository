package com.qa.Demoshop.factory;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Driveroptions {
	//Chrome/Firefox/edge- headless(without browser physically getting launched) ,private(incognito)
	
	public static ChromeOptions getChromeoptions(Boolean headless , Boolean privateMode) {
		ChromeOptions copts= new ChromeOptions();
		if(headless) {
			copts.addArguments("--headless");
		}
		if(privateMode) {
			copts.addArguments("--incognite");
		}
		return copts;
	}
	public static FirefoxOptions getFirefoxoptions(Boolean headless , Boolean privateMode) {
		FirefoxOptions fopts= new FirefoxOptions();
		if(headless) {
			fopts.addArguments("--headless");
		}
		if(privateMode) {
			fopts.addArguments("--incognite");
		}
		return fopts;
	}
	public static EdgeOptions getEdgeoptions(Boolean headless , Boolean privateMode) {
		EdgeOptions Eopts= new EdgeOptions();
		if(headless) {
			Eopts.addArguments("--headless");
		}
		if(privateMode) {
			Eopts.addArguments("--incognite");
		}
		return Eopts;
	}
	
	

}
