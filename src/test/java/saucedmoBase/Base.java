package saucedmoBase;



import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utilities.ScreenShotUtility;

public class Base {
	
	
	public  WebDriver driver;
	@Parameters("browser")
	@BeforeMethod(alwaysRun = true)
	public void intilizebrowser(String browser) throws Exception
	{
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else 
		{
			throw new Exception("invalid browser");
		}
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		 
		
	}
	@AfterMethod(alwaysRun = true)
	
	
	public void closeBrowser(ITestResult iTestResult) throws IOException
	{
		
		{
			if (iTestResult.getStatus() == ITestResult.FAILURE) 
		{
				ScreenShotUtility scrshot = new ScreenShotUtility();
			scrshot.getScreenshot(driver, iTestResult.getName());

		  }
		}
		driver.quit()	;
	

	}
}
