package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
	public WebDriver driver;
	
	@FindBy(xpath="//span[@data-test='shopping-cart-badge']")private WebElement ShoppingCartButton;
	@FindBy(xpath="//span[text()='Your Cart']")private WebElement ShoppingCartButtonText;
	@FindBy(xpath="//button[@id='checkout']")private WebElement checkOutButton;
	@FindBy(xpath="//span[text()='Checkout: Your Information']")private WebElement yourInformationPageText;
	
	public ShoppingCartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void ClickOnShoppingCartButton()
	{
		ShoppingCartButton.click();
	}
	public String getShoppingCartButtonText()
	{
		return ShoppingCartButtonText.getText();
		
	}
	public void ClickOncheckOutButton()
	{
		checkOutButton.click();
	}
	public String getyourInformationPageText()
	{
		return yourInformationPageText.getText();
		
	}
	

}
