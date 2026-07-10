package test_cases;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeSwitchWindow {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/window-focus.html";
		driver.get(url);  
		driver.manage().window().maximize();
        //store and print the name of the first window
		String handle = driver.getWindowHandle();
		System.out.println("the first window name is : "+handle);

		WebElement btnNewWindow = driver.findElement(By.id("open-window-btn")) ;
		btnNewWindow.click();
		
		 //store and print all the window
		Set <String> handles = driver.getWindowHandles();
		System.out.println("the name of all windows are : "+  handles);
		
		//pass window handle to other window
		for (String handle1 : handles) {
			driver.switchTo().window(handle1);
		}

		WebElement textField = driver.findElement(By.xpath("//input[@placeholder='Entrez votre texte ici']")) ;
		textField.sendKeys("test window");
		driver.quit();




	}

}
