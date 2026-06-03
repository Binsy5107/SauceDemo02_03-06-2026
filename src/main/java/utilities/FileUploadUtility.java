package utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;

public class FileUploadUtility {
	public void FileUploadUtilityUsingSendkeys(WebElement element,String path)
	{
		element.sendKeys(path);
	}
	
	public void FileUploadUtilityUsingRobotClass() throws AWTException
	{
		StringSelection ss=new StringSelection("C:\\Users\\Bincy\\git\\seleniumautomation\\AutomtionCourse\\src\\test\\resources\\CandidateManual.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		Robot robot=new Robot();
		robot.delay(4000);
		robot.keyPress (KeyEvent.VK_ENTER);
		robot.keyRelease (KeyEvent.VK_ENTER);
		robot.keyPress (KeyEvent.VK_CONTROL);
		robot.keyPress (KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress (KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
}
