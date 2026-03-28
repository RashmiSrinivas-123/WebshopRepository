package com.qa.Demoshop.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import Frameworkconstants.java.FrameworkPaths;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

public class ReadConfigProperty {
	Properties prop;
public ReadConfigProperty() throws FileNotFoundException {
	try {
	FileInputStream fis= new FileInputStream(FrameworkPaths.PROPERTYFILEPATH);
	prop= new Properties();
	prop.load(fis);
}
	catch(Exception e) {
		e.printStackTrace();
	}
}
	public String getProperty(String key) {
		return prop.getProperty(key);
	}
}
