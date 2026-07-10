package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyAndPaste {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/copy-paste.html";
		driver.get(url);  
		driver.manage().window().maximize();

		WebElement copyField = driver.findElement(By.id("copy-field"));
		WebElement pasteField = driver.findElement(By.id("paste-area"));
		
		copyField.sendKeys("Adopter de bonnes pratiques de test");
		copyField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		copyField.sendKeys(Keys.chord(Keys.CONTROL, "c")); 
		
		pasteField.sendKeys(Keys.chord(Keys.CONTROL, "v"));
		
		driver.quit();
		
	}

}
