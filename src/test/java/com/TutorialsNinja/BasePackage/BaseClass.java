package com.TutorialsNinja.BasePackage;

import java.time.Duration;
import java.util.logging.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.TutorialsNinja.UtilityPackage.Utility;
import io.github.bonigarcia.wdm.WebDriverManager;
import jdk.internal.org.jline.utils.Log;

public class BaseClass {
	public static WebDriver driver;
	static Logger Log;
	ChromeOptions chromeOptions;
	FirefoxOptions firefoxOptions;
	EdgeOptions edgeOptions;

	@BeforeMethod()
	public void setUp(String browserName) throws Throwable {

		Log = Logger.getLogger("TutorialsNinja");
		PropertyConfigurator.configure("log4j.properties");

		if (browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			Log.info("Chrome driver is setup");
			chromeOptions = new ChromeOptions();
			chromeOptions.addArguments("--disable-notifications");
			chromeOptions.setAcceptInsecureCerts(true);
			driver = new ChromeDriver(chromeOptions);
			Log.info("Chrome browser opened");
		} else if (browserName.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			Log.info("firefox browser is setup");
			firefoxOptions = new FirefoxOptions();
			firefoxOptions.addArguments("--disable-notifications");
			firefoxOptions.setAcceptInsecureCerts(true);
			driver = new FirefoxDriver(firefoxOptions);
			Log.info("Firefox browser opened");
		} else if (browserName.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			Log.info("edge browser is setup");
			edgeOptions = new EdgeOptions();
			edgeOptions.addArguments("--disable-notifications");
			edgeOptions.setAcceptInsecureCerts(true);
			driver = new EdgeDriver(edgeOptions);
			Log.info("Edge browser opened");
		} else {
			Log.info("Provide proper browser name from chrome, firefox, edge");
		}

		driver.manage().window().maximize();
		Log.info("Browser window maximized");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Log.info("Implicit wait applied");
		driver.get(Utility.getTestData("url"));
		Log.info("Navigated to the URL");

	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			Log.info("Browser closed");
		}
	}

}
