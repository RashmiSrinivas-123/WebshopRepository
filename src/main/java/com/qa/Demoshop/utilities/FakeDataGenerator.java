package com.qa.Demoshop.utilities;

import com.github.javafaker.Faker;

public class FakeDataGenerator {
	
	static Faker fakeData= new Faker();
	
	public static String getFirstname(){
		return fakeData.name().firstName();
	}
	
	public static String getLasttname(){
		return fakeData.name().lastName();
	}
	
	public static String getEmail(){
		return fakeData.internet().emailAddress();	
		}
	public static String getpassword(){
		return fakeData.internet().password(8, 16, true, true, true);
	}

}
