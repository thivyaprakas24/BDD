package com.qa.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	public WebDriver driver;// decalring webdriver as pubic

	public static ThreadLocal<WebDriver> tlLocal = new ThreadLocal<>();
	// used to run test parallely as well , will give set and get methods

	public WebDriver init_driver(String browser) {
		System.out.println("browser value is " + browser);

		if (browser.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			tlLocal.set(new ChromeDriver());// will set the driver coming from config
		}
		 else if (browser.equals("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			tlLocal.set(new FirefoxDriver());
		}
		else if (browser.equals("safari")) {
			WebDriverManager.safaridriver().setup();
		tlLocal.set(new SafariDriver());
	}
		else
		{
			System.out.println("please enter a correct browser name");
		}
		//as getDriver is a static method directly calling nd going some action.
		getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();
		return getDriver();
	}
	
	//this method will return a webdriver
	/*
	 * synchronized in parallel execution if 5 threads are running means all threads
	 * should be in sync thats why we are using synchronized
	 */
	public static synchronized WebDriver getDriver()
	{
		return tlLocal.get();
	}

}
