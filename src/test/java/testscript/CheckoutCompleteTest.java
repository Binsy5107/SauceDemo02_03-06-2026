package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CheckoutCompletePage;
import pages.InventoryPage;
import pages.LoginPage;
import pages.ShoppingCartPage;
import pages.UserInformationDetailsPage;
import saucedmoBase.Base;

public class CheckoutCompleteTest extends Base {
	@Test
	public void verifyUserIsAbleToCompletTheCheckout()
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
			
			
			String firstname="devan";
			String lastname="sekhar";
			String postalcode="69523";
			UserInformationDetailsPage userinformationdetailspage=new UserInformationDetailsPage(driver);
			userinformationdetailspage.enterUserInformationDeatils(firstname,lastname,postalcode);
			userinformationdetailspage.ClickOnContinueButton();
			boolean CheckoutSuccessfullMsg = userinformationdetailspage.getcheckOutPageSuccessFullMsg();			
			Assert.assertTrue(CheckoutSuccessfullMsg,"user  didnt get to the checkout page");
			
			
			CheckoutCompletePage checkoutcomplete=new CheckoutCompletePage(driver);
			checkoutcomplete.ClickOnFinishButton();
			boolean CheckoutCompleteTextIsDispalyed=checkoutcomplete.getCheckoutCompleteTextIsDispalyed();
			Assert.assertTrue(CheckoutCompleteTextIsDispalyed,"user is not able to checkout!");
			
			
	}

}
