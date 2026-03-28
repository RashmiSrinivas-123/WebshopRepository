package com.qa.Demoshop.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.Demoshop.base.BaseTest;
import com.qa.Demoshop.pageobjects.Registeruserpage;

import Frameworkconstants.java.Frameworkconstant;
import TestData.RegisterUserData;
@Listeners(ChainTestListener.class)

public class RegisterUserPageTest extends BaseTest {
	@BeforeMethod
	public void precondition() {
		registeruserpg=	(Registeruserpage) Welcomepg.selectlink("register");
	}
	
	@Test(dataProvider = "regData" ,dataProviderClass = RegisterUserData.class ,invocationCount = 2)
	public void registerUserTest(String fn, String ln, String email, String pws) {
		String expectedPageUrl=Frameworkconstant.REGISTERPAGEURL;
	    String  actualPageUrl=	registeruserpg.validateRegisterPageURL();
	    Assert.assertEquals(actualPageUrl, expectedPageUrl);
	    
	    Reporter.log("Register page is validated" , true);
	    ChainTestListener.log("Register page is validated");
	   String expectedconfirmmsg=Frameworkconstant.CONFIRMATION_PAGE;
	   String actualconfirmsg = registeruserpg.registerUser("male", fn, ln, email, pws);
	//   String actualconfirmsg=registeruserpg.registerUser("male", FakeDataGenerator.getFirstname(), FakeDataGenerator.getLasttname(), FakeDataGenerator.getEmail(), FakeDataGenerator.getpassword());
	 Assert.assertEquals(actualconfirmsg, expectedconfirmmsg);
	 Reporter.log("User registered" ,true);
	 ChainTestListener.log("User registered");
	 registeruserpg.Logout();
	    
	
	}

}
