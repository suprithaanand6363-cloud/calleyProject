package genericUtility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This is a utility class which have the functionalities present selenium
 *
 */
public class SeleniumUtility {
	/**
	 * This is a generic method to access a web application
	 * 
	 * @param driver
	 * @param url
	 */
	public void accessApplication(WebDriver driver, String url) {
		driver.get(url);
	}

	/**
	 * 
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}

	/**
	 * 
	 * @param driver
	 * @param maxTime
	 */
	public void implicitlyWait(WebDriver driver, int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}

	/**
	 * 
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}

	/////// *******Handling DropDown******///////

	/**
	 * 
	 * @param dropdown
	 * @param index
	 */
	public void selectOptionByIndex(WebElement dropdown, int index) {
		Select sel = new Select(dropdown);
		sel.selectByIndex(index);
	}

	/**
	 * 
	 * @param dropdownEle
	 * @param value
	 */
	public void selectOptionByValue(WebElement dropdownEle, String value) {
		Select sel = new Select(dropdownEle);
		sel.selectByValue(value);
	}

	/**
	 * 
	 * @param dropdown
	 * @param visibleText
	 */

	public void selectOptionByVisibleText(WebElement dropdown, String visibleText) {
		Select sel = new Select(dropdown);
		sel.selectByVisibleText(visibleText);
	}


	////////// *********Taking WebPage ScreenShot*************/////////////
	/**
	 * @throws Exception 4
	 */
	public String getWebpageScreenShot(WebDriver driver, String screenshotName) throws Exception {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\Screenshot\\" + screenshotName + ".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath(); // Used For listeners For Storing The ScreenShot of wePage in report

	}

//////////*********handling file upload*************/////////////

	public void handlingFileUpload(String path) throws Exception {
		Robot rb = new Robot();
		rb.delay(2000);

		StringSelection file = new StringSelection(path);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(file, null);

		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);

		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);

	}

}
