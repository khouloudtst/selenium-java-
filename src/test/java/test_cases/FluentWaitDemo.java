package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.NoSuchElementException;
public class FluentWaitDemo {

	public static void main(String[] args) {
	
		WebDriver driver =  new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 driver.manage().window().maximize();

	        driver.get("https://qatraining.fr/pages/features/login.html");

	        Wait<WebDriver> wait = new FluentWait<>(driver)
	                .withTimeout(Duration.ofSeconds(5))
	                .pollingEvery(Duration.ofSeconds(1))
	                .ignoring(NoSuchElementException.class); 

	        WebElement username = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.id("username")));

	        username.sendKeys("admin");

	        WebElement password = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.id("password")));

	        password.sendKeys("admin123");

	        WebElement loginBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));

	        loginBtn.click();

	        System.out.println("Login effectué avec succès !");
		


	}

}
