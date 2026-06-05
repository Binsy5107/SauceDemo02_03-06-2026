package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.InventoryPage;
import pages.LoginPage;
import saucedmoBase.Base;

public class InventoryTest extends Base {

	@Test(groups= {"smoke"})
	public void verifyUserIsAbleToAddItemToCart()
	{ 
		String username="standard_user";
		String password="secret_sauce";
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterusername(username);
		loginpage.enterpassword(password);
		loginpage.clickLogin();
		
		InventoryPage inventorypage=new InventoryPage(driver);
		inventorypage.ClickOnAddToCartButtonOfBackPack();
		String count=inventorypage.getShoppingCartBadgeCount();
		Assert.assertEquals(count, "1","  Cart badge count is wrong! Expected 1 but got: " + count);
	}
	
}
