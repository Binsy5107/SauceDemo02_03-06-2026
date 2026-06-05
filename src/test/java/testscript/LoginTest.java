package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.InventoryPage;
import pages.LoginPage;
import saucedmoBase.Base;
import utilities.ExcelUtility;

public class LoginTest extends Base{
@Test(dataProvider="logindata")
	public void verifyvalidusernamepasswordcredntails(String username,String password) throws IOException
	{ 
	
	//String username="standard_user";
	//String password="secret_sauce";
	 //String username=ExcelUtility.getStringData(1, 0, "Login");
	//String  password=ExcelUtility.getStringData(1,1,"Login");
		//LoginPage loginpage=new LoginPage(driver);
		//loginpage.enterusername(username);
		//loginpage.enterpassword(password);
		//loginpage.clickLogin();
	InventoryPage inventorypage=new LoginPage(driver).enterusername(username).enterpassword(password).clickLogin()
		;
		
		String expectedURL = "https://www.saucedemo.com/inventory.html";
	    String actualURL = driver.getCurrentUrl();
	    Assert.assertEquals(actualURL, expectedURL, " Login  Failed — URL did not match!");
	}

@DataProvider(name = "logindata")
public Object[][] getDataFromDataProvider() {
	return new Object[][] { 
		new Object[] {"standard_user",   "secret_sauce"},  
		new Object[] {"locked_out_user", "secret_sauce"},  
		new Object[] {"problem_user",    "secret_sauce"}  };
	// or we can pass values through excel file
	// return new Object[][] { new Object[] { ExcelUtility.getStringData(2, 0,"LoginPage")};
	 
        
} 
}
