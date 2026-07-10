package test_cases;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FileUpload2 {

	public WebDriver driver;
	public WebDriverWait wait;
	public static String FILEPATH = ("C:\\Users\\GOTECH\\Desktop\\formation elite\\paris\\Sunflower_from_Silesia2.JPG");

	@BeforeClass
	public void setup() {

		driver =  new ChromeDriver();
		driver.navigate().to("https://blueimp.github.io/jQuery-File-Upload/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().window().maximize();

	} 

	@Test
	public void fileUploadTest() {

		WebElement btnUploadFile = driver.findElement(By.cssSelector(".btn.btn-success.fileinput-button"));
		wait.until(ExpectedConditions.elementToBeClickable(btnUploadFile));

		btnUploadFile.click();

		uploadFileWithRobot(FILEPATH);
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}


	//File upload by robot class
	public void uploadFileWithRobot(String pathFile) {
//copier path
		StringSelection stringsSelection = new StringSelection(pathFile);
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard(); //empl
		clipboard.setContents(stringsSelection, null);
//
		Robot robot = null;
		try {
			robot = new Robot();
		}catch(AWTException e) {
			e.printStackTrace();
		}

		robot.delay(250);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.delay(150);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

} 