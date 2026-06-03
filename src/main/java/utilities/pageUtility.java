package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class pageUtility {
	public void dropDownSelectByVisibleText(WebElement element,String text)
	{
		Select select= new Select(element);
		select.selectByVisibleText(text);
	}

	public void dropDownSelectByIndex(WebElement element,int index)
	{
		Select select= new Select(element);
		select.selectByIndex(index);
	}
	public void rightClick(WebElement element,WebDriver driver)
	{
		Actions action = new Actions(driver);
		action.contextClick(element).build().perform();
	}
	public void dragAndDrop(WebElement drag,WebElement drop,WebDriver driver)
	{
		Actions action = new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
	}
	public void mouseHover(WebElement element,WebDriver driver)
	{
		Actions action = new Actions(driver);
		action.moveToElement(element).build().perform();
	}
	public void doubleClick(WebElement element,WebDriver driver)
	{
		Actions action = new Actions(driver);
		action.doubleClick(element).build().perform();
	}
	
	public void javascriptClick(WebDriver driver,WebElement element)
{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", element);
		}
	public void javascriptScrolltoElement(WebDriver driver,WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	public void javascriptSetToValue(WebDriver driver,String value,WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='alpha';", element);
	}
	
	
	}
