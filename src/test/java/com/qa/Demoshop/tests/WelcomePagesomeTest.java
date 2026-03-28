package com.qa.Demoshop.tests;

import org.testng.Assert;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.Demoshop.base.BaseTest;
@Listeners(ChainTestListener.class)

public class WelcomePagesomeTest extends BaseTest {
	@Test
	
	public void checkRegisterLink()
	{
	Boolean	visibilityofRegisterLink= Welcomepg.visibilityofRegisterlink();
	Assert.assertTrue(visibilityofRegisterLink);
	Reporter.log("Resiterlinkvalidated" , true);
	ChainTestListener.log("Resiterlinkvalidated");
	//Assert.fail(); //Used to capture the screenshot
		}
@Test
	public void checkLoginLink()
	{
	Boolean	visibilityofLoginLink= Welcomepg.visibilityofloginlink();
	Assert.assertTrue(visibilityofLoginLink);
	Reporter.log("Loginlinkvalidated" , true);
	ChainTestListener.log("Loginlinkvalidated");
		}
@Test
	public void checkshoppingcartink()
	{
	Boolean	visibilityofshoppingcartLink= Welcomepg.visibilityofShoppingcartlink();
	Assert.assertTrue(visibilityofshoppingcartLink);
	Reporter.log("shoppinginkvalidate" , true);
	ChainTestListener.log("shoppinginkvalidate");
		}
	@Test
	public void checkWishlistink()
	{
	Boolean	visibilityofwishlistLink= Welcomepg.visibilityofWishlistlink();
	Assert.assertTrue(visibilityofwishlistLink);
	Reporter.log("wishinkvalidate" , true);
	ChainTestListener.log("wishinkvalidate");
		}
}
