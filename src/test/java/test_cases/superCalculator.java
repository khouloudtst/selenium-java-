package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class superCalculator {

	public static void main(String[] args) {
		WebDriver driver =  new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://juliemr.github.io/protractor-demo/");

		driver.manage().window().maximize();
	
        WebElement first = driver.findElement(By.cssSelector("input[ng-model='first']"));
        first.sendKeys("5");

       
        WebElement second = driver.findElement(By.cssSelector("input[ng-model='second']"));
        second.sendKeys("8");

    
        Select operator = new Select(driver.findElement(By.cssSelector("select[ng-model='operator']")));
        operator.selectByVisibleText("+");

      
        driver.findElement(By.id("gobutton")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h2.ng-binding")));

        
        String actualResult = result.getText();

        System.out.println("Résultat = " + actualResult);

     
        Assert.assertEquals(actualResult, "13");

        System.out.println("Test réussi !");

        
        driver.quit();
    
}
		
		]
		
		
		
		
		
	}


