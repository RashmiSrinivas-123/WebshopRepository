package com.qa.Demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.qa.Denoshop.exceptions.FrameworkExceptions;

public class Welcomepage extends BasePage {

	
		final private By Registerlink= By.xpath("//a[.='Register']");
		final private By loginlink=By.xpath("//a[.='Log in']");
		final private By Shoppingcartlink= By.xpath("//span[.='Shopping cart']");
		final private By Wishlistlink= By.xpath("//span[.='Wishlist']");
		
	private	By selectLinkMenu(String linkName){ //to access any links on the welcome page like registerpage , login page etc
		return	By.xpath("//a[@href='/" +linkName+ "']");
		}
		
		public Welcomepage(WebDriver driver) {
			super(driver);
	}
		public BasePage selectlink(String linkName) { // to perform actions on the selected element like register , login etc
			elementActions.clickOnElement(selectLinkMenu(linkName));
			switch(linkName) {
			case "register" : return new Registeruserpage(driver);
			default: Reporter.log("Invalid link passed" , true);
			throw new FrameworkExceptions("==Invalid link name passed");
			}
		}
		public Boolean visibilityofRegisterlink() {
		return	elementActions.elementDisplayedonUI(Registerlink);
		}
		
		public Boolean visibilityofloginlink() {
			return	elementActions.elementDisplayedonUI(loginlink);
			}

		public Boolean visibilityofShoppingcartlink() {
			return	elementActions.elementDisplayedonUI(Shoppingcartlink);
			}
		
		public Boolean visibilityofWishlistlink() {
			return	elementActions.elementDisplayedonUI(Wishlistlink);
			}

}
