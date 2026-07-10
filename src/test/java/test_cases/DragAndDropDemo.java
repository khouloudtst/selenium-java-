package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/drag-drop.html";
		driver.get(url);  // il faut injecter jdd en dur en code
		driver.manage().window().maximize();

		WebElement source = driver.findElement(By.id("drag-item"));
		WebElement target = driver.findElement(By.id("drop-zone"));
		Actions action = new Actions(driver); 
		action.dragAndDrop(source, target).perform();
		Thread.sleep(3000);
		
		String succesMsg = driver.findElement(By.id("success-popup")).getText();
		System.out.println(succesMsg);
		String text = "Déposé avec succès";
		if (succesMsg.equals(text)) {
			System.out.println("PASS: Source is dropped to target as axpected"); 	
		}
		else {
			System.out.println("FAIL: Source could not be dropped to target as axpected");
		}
		
		driver.quit();
	}

}
