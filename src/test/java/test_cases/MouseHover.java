package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/mouse-hover.html";
		driver.get(url);  
		driver.manage().window().maximize();

		WebElement mouseHover = driver.findElement(By.xpath("//button[normalize-space()='Hover me']"));
		
		Actions action = new Actions(driver);
		
			action.moveToElement(mouseHover).perform() ;
		
		//	driver.quit();
	}

}
