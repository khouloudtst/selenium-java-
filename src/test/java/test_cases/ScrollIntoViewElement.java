package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollIntoViewElement {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://www.browserstack.com/guide/selenium-scroll-tutorial";
		driver.get(url);  
		driver.manage().window().maximize();
       
		WebElement linkText = driver.findElement(By.linkText("How to run Selenium tests using Firefox Driver"));
		
		// scrolling down the page till element is found
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("argumets[0].scrollIntoView();", linkText);
		 
		driver.quit();
	}

}
