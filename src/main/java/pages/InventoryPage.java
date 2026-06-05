package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class InventoryPage {
	
	public WebDriver driver;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")private WebElement AddToCartButtonOfBackPack;
	@FindBy(xpath="//span[@data-test='shopping-cart-badge']")private WebElement ShoppingCartBadge;
	
	
	public InventoryPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}



	public InventoryPage ClickOnAddToCartButtonOfBackPack()
	{
		AddToCartButtonOfBackPack.click();
		return this;
	}
	
	public String getShoppingCartBadgeCount()
	{
		return ShoppingCartBadge.getText();
		
	}

}
