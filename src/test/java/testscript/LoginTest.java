package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;


import pages.LoginPage;
import saucedmoBase.Base;
import utilities.ExcelUtility;

public class LoginTest extends Base{
@Test(groups = {"smoke"})
	public void verifyvalidusernamepasswordcredntails() throws IOException
	{ 
	
	//String username="standard_user";
	//String password="secret_sauce";
	String username=ExcelUtility.getStringData(2, 0, "Login");
	String password=ExcelUtility.getStringData(2,1,"Login");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterusername(username);
		loginpage.enterpassword(password);
		loginpage.clickLogin();
		
		String expectedURL = "https://www.saucedemo.com/inventory.html";
	    String actualURL = driver.getCurrentUrl();
	    Assert.assertEquals(actualURL, expectedURL, 
	                        "Login Failed — URL did not match!");
	}
}
