package com.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	//Properties is class that will read and give value of a property
	private Properties prop;
	
	//as prop is private we need to use encapsulation to initialise it
	
	public Properties init_prop()
	{
		prop = new Properties();// creating object for Properties class
		try {
			FileInputStream ip = new FileInputStream("C:\\Users\\THIVYPRAKAS\\javateaching\\Framework\\CucumberPOM\\src\\test\\resources\\config\\config.properties");
				prop.load(ip);
			} 
		 catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		catch (IOException e) {
				e.printStackTrace();
			}
		return prop;
		
		
	}
	

}
