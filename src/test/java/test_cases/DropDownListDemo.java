package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownListDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/dropdown.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement list = driver.findElement(By.id("dropdown-menu"));
		Select droprDownList = new Select(list);

		//Select By Value
		//droprDownList.selectByValue("2");

		//Select By Index
		//droprDownList.selectByIndex(3);

		//Select By Visible Text
		droprDownList.selectByVisibleText("Option 1");

		driver.quit(); 

	}

}
