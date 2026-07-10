package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseDemo {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/index.html";
		driver.get(url);  // il faut injecter jdd en dur en code
		driver.manage().window().maximize();
		
		WebElement iconRessource = driver.findElement(By.xpath("//a[@aria-label='Redirection vers GitHub']//div[@class='icon-container']"));
		iconRessource.click();
		driver.close();   // ferme derniere page controlé par le driver
		//driver.quit(); //ferme tt
		
	}

}
