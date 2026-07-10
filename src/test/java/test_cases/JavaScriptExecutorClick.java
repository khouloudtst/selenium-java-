package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorClick {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		driver.manage().window().maximize();
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']")) ; 
		
		
		//click on login button using javascriptExecutor
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("argument[0].click();", btnLogin);
		
		 driver.switchTo().alert().accept();
		
		 driver.quit();	 
		 
		 
	}
	
	

}
