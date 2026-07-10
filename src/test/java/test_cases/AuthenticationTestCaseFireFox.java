package test_cases;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthenticationTestCaseFireFox {

	public static void main(String[] args) throws InterruptedException {
		//Open Browser 
		WebDriver driver =  new FirefoxDriver();

		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//Open URL App
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		//maximize browser
		driver.manage().window().maximize();

		//wait 3 sec 
		Thread.sleep(300);

		///Fill username
		driver.findElement(By.name("username")).clear();

		driver.findElement(By.name("username")).sendKeys("Admin");

		//Fill password
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin123");

		//Click On Login
		//driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement btnLogin;
		btnLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type=\"submit\"]")));

		btnLogin.click(); 

		//Click On Login
		//driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

		//Validate Home Page
		String homePage = driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']")).getText();
		Assertions.assertEquals(homePage, "Dashboard");
		
		//Kill Session
		driver.quit();
	}

}
