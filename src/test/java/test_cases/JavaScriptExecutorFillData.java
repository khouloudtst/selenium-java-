package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorFillData {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		driver.manage().window().maximize();
		WebElement username = driver.findElement(By.id("username")) ; 
		
		
		//click on login button using javascriptExecutor
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
	//	js.executeScript("argument[0].value = 'khouloud' ; ", username);
		js.executeScript("arguments[0].setAttribute('value','khouloud');", username);

		
		driver.quit();
		
	}

}
