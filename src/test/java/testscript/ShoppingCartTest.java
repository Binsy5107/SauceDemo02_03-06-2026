package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.InventoryPage;
import pages.LoginPage;
import pages.ShoppingCartPage;
import saucedmoBase.Base;

public class ShoppingCartTest extends Base{
	@Test
	public void verifyUserIsAbleToClickOnShoppingCartAndCheckOutBtton()
	{
		String username="standard_user";
		String password="secret_sauce";
			LoginPage loginpage=new LoginPage(driver);
			loginpage.enterusername(username);
			loginpage.enterpassword(password);
			loginpage.clickLogin();
			
			InventoryPage inventorypage=new InventoryPage(driver);
			inventorypage.ClickOnAddToCartButtonOfBackPack();
			
			
			ShoppingCartPage shoppingcartpage=new ShoppingCartPage(driver);
			shoppingcartpage.ClickOnShoppingCartButton();
			shoppingcartpage.getShoppingCartButtonText();
			shoppingcartpage.ClickOncheckOutButton();
			String Text=shoppingcartpage.getyourInformationPageText();
			Assert.assertEquals(Text, "Checkout: Your  Information","The text we got  doesnt match!");
	
	}

}
