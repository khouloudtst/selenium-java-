package test_cases;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://qatraining.fr/pages/features/double-click.html");

		driver.manage().window().maximize();
		
		WebElement btnDoubleClick = driver.findElement(By.id("double-click-btn"));
		//initiate Actions class
		
		Actions action = new Actions(driver);
		action.doubleClick(btnDoubleClick).build().perform();
		
		String succesMsg = driver.findElement(By.id("success-message")).getText();
		Assertions.assertEquals(succesMsg, "Double clic détecté avec succès");
		driver.quit();
	}

}
