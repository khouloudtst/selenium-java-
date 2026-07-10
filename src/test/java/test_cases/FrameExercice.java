package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExercice {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://rediff.com/";
		driver.get(url);  // il ne faut pas !!!! injecter jdd en dur en code
		driver.manage().window().maximize();
		//SWITCH TO THE FRAME
		
		driver.switchTo().frame("moneyiframe");
		
		WebElement nse = driver.findElement(By.id("nseindex"));
		String valueNSE = nse.getText();
		System.out.println(valueNSE);
		driver.quit();
		

		
	}

}
