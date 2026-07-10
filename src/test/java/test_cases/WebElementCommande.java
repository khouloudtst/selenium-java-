package test_cases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommande {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);  
		driver.manage().window().maximize();

		WebElement username = driver.findElement(By.id("username")) ;
		WebElement password = driver.findElement(By.id("password")) ;
		WebElement btnlogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']")) ;
	
		username.clear();
		username.sendKeys("khouloud");
		password.clear();
		password.sendKeys("qa123");

		btnlogin.click();

		driver.switchTo().alert().accept();
		//dimension 
		Dimension dimension = username.getSize();
		System.out.println("height coordinate : " + dimension.height);
		System.out.println("width coordinate : " + dimension.width);

		//localization of element
		Point point = password.getLocation() ;
		System.out.println("X coordinate" + point.x); 
		System.out.println("X coordinate" + point.y);

		//vérifier si un element est affiché = displayed
		boolean result1 = username.isDisplayed();
		System.out.println(result1);
		
		//vérifier si un element est activé
		boolean result2 = password.isEnabled();
		System.out.println(result2);
		
		//vérifier si un element est existe
		List <WebElement> loginBtn = driver.findElements(By.xpath("//button[normalize-space()='Se connecter']"));
		if (loginBtn.size() !=0) {
			System.out.println("the login button is exist");
		}
		else {
			System.out.println("the login button does not exist");
		}
	}


}
