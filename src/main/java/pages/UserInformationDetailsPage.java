package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserInformationDetailsPage {

	public WebDriver driver;
	
@FindBy(xpath="//input[@id='first-name']")private WebElement firstName;
@FindBy(xpath="//input[@id='last-name']")private WebElement lastName;
@FindBy(xpath="//input[@id='postal-code']")private WebElement postalCode;
@FindBy(xpath="//input[@id='continue']")private WebElement ContinueButton;
@FindBy(xpath="//span[text()='Checkout: Overview']")private WebElement checkOutPageIsDisplay;

public UserInformationDetailsPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void enterUserInformationDeatils(String firstname2, String lastname2, String postalcode2) 
{
	firstName.sendKeys(firstname2);
	lastName.sendKeys(lastname2);
	postalCode.sendKeys(postalcode2);

	
	}
public void ClickOnContinueButton()
{
	ContinueButton.click();
}
public boolean getcheckOutPageSuccessFullMsg() 
{
	return checkOutPageIsDisplay.isDisplayed();
	
}

}
