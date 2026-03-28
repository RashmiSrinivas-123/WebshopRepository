package com.qa.Demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class Registeruserpage extends BasePage {
	
	public By genderLocator(String gender){
	return	By.xpath("//input[@id='gender-" +gender+"']");
	}
	
	
	final private By fntf= By.name("FirstName");
	final private By lntf= By.name("LastName");
	final private By emailtf= By.name("Email");
	final private By pwstf= By.name("Password");
	final private By confrimpwtf= By.name("ConfirmPassword");
	final private By RegisterBtn= By.name("register-button");
	final private By registerconfirmmsg= By.xpath("//div[@class=\"result\"]");
	final private By logoutBtn=By.xpath("//a[@href='/logout']");
	
	
   public Registeruserpage(WebDriver driver) {
		super(driver);
		
	}
   
   public String registerUser(String gender , String fn,String ln, String email,String pws) {
	   elementActions.clickOnElement(genderLocator(gender));
	   Reporter.log("The selected gender is :" +gender , true);
	   elementActions.enterValue(fntf, fn);
	   Reporter.log("First name is:" +"\t" +fn, true);
	   elementActions.enterValue(lntf, ln);
	   Reporter.log("Last name is:" +"\t" +ln, true);
	   elementActions.enterValue(emailtf, email);
	   Reporter.log("Email is:" +"\t" +email, true);
	   elementActions.enterValue(pwstf, pws);
	   Reporter.log("Password is:" +"\t" +pws, true);
	   elementActions.enterValue(confrimpwtf, pws);
	   Reporter.log("Confirm pwd is:" +"\t" +pws, true);
	   elementActions.clickOnElement(RegisterBtn);
	   return elementActions.fetchElementText(registerconfirmmsg);
   }

	public String validateRegisterPageURL(){
	return	driverActions.getPageUrl();
	}
	
public void Logout() {
	elementActions.clickOnElement(logoutBtn);
}
}
