package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage {
	
	public WebDriver drievr;
	
	@FindBy(xpath="//button[@id='finish']")private WebElement FinishButton;
	@FindBy(xpath="//span[text()='Checkout: Complete!']")private WebElement CheckoutCompleteTextIsDispalyed;
	
	public CheckoutCompletePage(WebDriver driver) {
		this.drievr=driver;
		PageFactory.initElements(driver, this);
	}

	public void ClickOnFinishButton()
	{
		FinishButton.click();
	}
	
	public boolean getCheckoutCompleteTextIsDispalyed()
	{
		return CheckoutCompleteTextIsDispalyed.isDisplayed();
		
	}

}
