package com.crm.configuration;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.xml.XmlTest;

import com.crm.pom_classes.LoginPage;
import com.crm.utility.PropertyUtility;
import com.crm.utility.ThreadSafeClass;

public class BaseCLass {
	WebDriver driver;
	PropertyUtility pro;
	
	@BeforeSuite
	public void configBS() {
		// DB connection
	}
	
	@BeforeClass
	public void configBC(XmlTest test) {
		pro = new PropertyUtility();
		String browser =pro.getDataFromProperties("browser");
		String url = pro.getDataFromProperties("url");
		if(browser.isEmpty() || browser == null) {
			browser = test.getParameter("browser");
			if(browser.isEmpty() || browser == null) {
				browser = System.getProperty("browser");
				
			}
		}
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new SafariDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new SafariDriver();
		}
		
		ThreadSafeClass.setDriver(driver);
		driver = ThreadSafeClass.getDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
				
				
				
	} 
	
	@BeforeMethod
	public void configBM() {
		pro = new PropertyUtility();
		String userName = pro.getDataFromProperties("userName");
		String pwd = pro.getDataFromProperties("password");
		LoginPage lp=new LoginPage(driver);
		lp.login(userName, pwd);
	}
	
	@AfterMethod
	public void configAM() {
		
	}
	
	
	@AfterClass
	public void configAC() {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.quit();
	}
	
	@AfterSuite
	public void configAS() {
		//close DB connection
	}
}
