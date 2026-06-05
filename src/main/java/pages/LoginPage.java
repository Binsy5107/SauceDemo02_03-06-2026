package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;

	@FindBy(xpath="//input[@id='user-name']")private WebElement username;
	@FindBy(xpath="//input[@id='password']")private WebElement password;
	@FindBy(xpath="//input[@id='login-button']")private WebElement login;
	
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	public LoginPage enterusername(String username2)
	{
		username.sendKeys(username2);
		return this;
	}
	public LoginPage enterpassword(String password2)
	{
		password.sendKeys(password2);
		return this;
	}
	public InventoryPage clickLogin()
	{
		login.click();
		return new InventoryPage(driver);
	}
}
