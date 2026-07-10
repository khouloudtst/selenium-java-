package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class placeHolderDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/placeholder.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement placeHolder = driver.findElement(By.id("modern-input")) ;
		
		String placeHolderTxt  = placeHolder.getDomAttribute("placeholder");
         System.out.println("Votre texte ici..." + placeHolderTxt );
		
		driver.quit();
	}

}
