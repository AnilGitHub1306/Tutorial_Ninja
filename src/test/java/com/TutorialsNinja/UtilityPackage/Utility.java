package com.TutorialsNinja.UtilityPackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class Utility 
{
	public static String getTestData(String testDataName) throws Throwable 
	{
		File file = new File("./testData/config.properties");
		FileInputStream fileInput = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fileInput);
		return prop.getProperty(testDataName);
	}
}
