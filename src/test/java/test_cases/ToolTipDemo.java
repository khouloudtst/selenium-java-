package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTipDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/tooltip.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement toolTip = driver.findElement(By.xpath("//div[@class='tooltip-classic']")) ;
		
		String tooltipTxt  = toolTip.getDomAttribute("data-tooltip");
		System.out.println("Ceci est un tooltip classique" + tooltipTxt);
		
		driver.quit();
				}

}
