
package test_cases;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumJunit {

	private WebDriver driver;

	@BeforeEach
	public void setup() {
		driver =  new ChromeDriver();
		driver.get("https://qatraining.fr/pages/features/login.html");
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.manage().window().maximize();
	}

	@Test
	public void validUserCredential() {

		WebElement username = driver.findElement(
				By.id
				("username"));
		WebElement password = driver.findElement(
				By.id
				("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));

		username.clear();
		username.sendKeys("Admin");
		password.clear();
		password.sendKeys("Admin123");

		btnLogin.click
		();

		// accept alert
		driver.switchTo().alert().accept();
	}

	@Test
	public void invalidUserCredential() {

		WebElement username = driver.findElement(
				By.id
				("username"));
		WebElement password = driver.findElement(
				By.id
				("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
	
		username.clear();
		username.sendKeys("Ahmed");
		password.clear();
		password.sendKeys("Ahmed123");

		btnLogin.click
		();

		// accept alert
		driver.switchTo().alert().accept();
	}

	@AfterEach
	public void tearDown() {
		driver.quit();
	}

} 