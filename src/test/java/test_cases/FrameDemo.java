package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/frame-button.html";
		driver.get(url);  // il ne faut pas!! injecter jdd en dur en code
		driver.manage().window().maximize();
		
		driver.switchTo().frame("button-frame");
		WebElement btnFrame = driver.findElement(By.id("frame-button"));
		btnFrame.click();
		driver.switchTo().alert().accept();
		driver.quit();

	}

}
